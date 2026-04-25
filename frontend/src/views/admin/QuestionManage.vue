<template>
  <div class="card-container">
    <div style="display: flex; justify-content: space-between; margin-bottom: 20px;">
      <h3 style="font-size: 18px; font-weight: 600;">
        <el-icon><Document /></el-icon>
        问题管理
      </h3>
      <el-button type="primary" @click="handleAdd">
        <el-icon><Plus /></el-icon>
        新增问题
      </el-button>
    </div>

    <el-form :inline="true" style="margin-bottom: 20px;">
      <el-form-item label="问题分类">
        <el-select v-model="searchCategoryId" placeholder="全部分类" clearable @change="loadData">
          <el-option
            v-for="item in categories"
            :key="item.id"
            :label="item.name"
            :value="item.id"
          />
        </el-select>
      </el-form-item>
    </el-form>

    <el-table :data="tableData" v-loading="loading" border stripe>
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column label="分类" width="100">
        <template #default="{ row }">
          <el-tag type="info">{{ getCategoryName(row.categoryId) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="questionText" label="问题内容" min-width="300" show-overflow-tooltip />
      <el-table-column label="问题类型" width="100">
        <template #default="{ row }">
          <el-tag :type="row.questionType === 'SINGLE' ? 'primary' : 'success'">
            {{ row.questionType === 'SINGLE' ? '单选' : '多选' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="选项数量" width="100">
        <template #default="{ row }">
          {{ row.options?.length || 0 }} 个选项
        </template>
      </el-table-column>
      <el-table-column label="启用状态" width="100">
        <template #default="{ row }">
          <el-tag :type="row.isActive ? 'success' : 'danger'">
            {{ row.isActive ? '启用' : '禁用' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="sortOrder" label="排序" width="80" />
      <el-table-column label="操作" width="180" fixed="right">
        <template #default="{ row }">
          <div class="table-action">
            <el-button type="primary" link @click="handleEdit(row)">编辑</el-button>
            <el-button type="danger" link @click="handleDelete(row)">删除</el-button>
          </div>
        </template>
      </el-table-column>
    </el-table>
  </div>

  <el-dialog
    v-model="dialogVisible"
    :title="isEdit ? '编辑问题' : '新增问题'"
    width="600px"
    :close-on-click-modal="false"
  >
    <el-form :model="form" :rules="rules" ref="formRef" label-width="100px">
      <el-form-item label="问题分类" prop="categoryId">
        <el-select v-model="form.categoryId" placeholder="请选择分类" style="width: 100%;">
          <el-option
            v-for="item in categories"
            :key="item.id"
            :label="item.name"
            :value="item.id"
          />
        </el-select>
      </el-form-item>

      <el-form-item label="问题内容" prop="questionText">
        <el-input v-model="form.questionText" type="textarea" :rows="2" placeholder="请输入问题内容" />
      </el-form-item>

      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="问题类型" prop="questionType">
            <el-radio-group v-model="form.questionType">
              <el-radio label="SINGLE">单选</el-radio>
              <el-radio label="MULTI">多选</el-radio>
            </el-radio-group>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="启用状态">
            <el-switch v-model="form.isActive" />
          </el-form-item>
        </el-col>
      </el-row>

      <el-form-item label="排序">
        <el-input-number v-model="form.sortOrder" :min="0" />
      </el-form-item>

      <el-divider>问题选项</el-divider>

      <div style="margin-bottom: 15px;">
        <el-button type="primary" size="small" @click="addOption">
          <el-icon><Plus /></el-icon>
          添加选项
        </el-button>
      </div>

      <el-table :data="form.options" border size="small">
        <el-table-column label="序号" type="index" width="60" />
        <el-table-column label="选项内容" min-width="200">
          <template #default="{ row, $index }">
            <el-input v-model="row.optionText" placeholder="选项内容" size="small" />
          </template>
        </el-table-column>
        <el-table-column label="分值" width="120">
          <template #default="{ row, $index }">
            <el-input-number v-model="row.optionValue" :min="0" :max="100" size="small" />
          </template>
        </el-table-column>
        <el-table-column label="排序" width="100">
          <template #default="{ row, $index }">
            <el-input-number v-model="row.sortOrder" :min="0" size="small" />
          </template>
        </el-table-column>
        <el-table-column label="操作" width="80">
          <template #default="{ $index }">
            <el-button type="danger" link size="small" @click="removeOption($index)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-form>

    <template #footer>
      <el-button @click="dialogVisible = false">取消</el-button>
      <el-button type="primary" :loading="submitting" @click="handleSubmit">确定</el-button>
    </template>
  </el-dialog>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Document, Plus } from '@element-plus/icons-vue'
import { getCategories, getQuestions } from '@/api'

const loading = ref(false)
const dialogVisible = ref(false)
const submitting = ref(false)
const isEdit = ref(false)
const formRef = ref(null)
const categories = ref([])
const searchCategoryId = ref(null)

const tableData = ref([])

const defaultForm = {
  categoryId: null,
  questionText: '',
  questionType: 'SINGLE',
  isActive: true,
  sortOrder: 0,
  options: []
}

const form = reactive({ ...defaultForm })

const rules = {
  categoryId: [{ required: true, message: '请选择分类', trigger: 'change' }],
  questionText: [{ required: true, message: '请输入问题内容', trigger: 'blur' }]
}

const categoryMap = computed(() => {
  const map = {}
  categories.value.forEach(item => {
    map[item.id] = item.name
  })
  return map
})

function getCategoryName(id) {
  return categoryMap.value[id] || '未知'
}

onMounted(() => {
  loadCategories()
  loadData()
})

async function loadCategories() {
  try {
    const res = await getCategories()
    categories.value = res.data || []
  } catch (error) {
    console.error('加载分类失败', error)
  }
}

async function loadData() {
  loading.value = true
  try {
    const res = await getQuestions()
    let data = res.data || []
    if (searchCategoryId.value) {
      data = data.filter(item => item.categoryId === searchCategoryId.value)
    }
    tableData.value = data
  } catch (error) {
    ElMessage.error('加载数据失败')
  } finally {
    loading.value = false
  }
}

function handleAdd() {
  isEdit.value = false
  Object.assign(form, { ...defaultForm, options: [] })
  dialogVisible.value = true
}

function handleEdit(row) {
  isEdit.value = true
  form.id = row.id
  form.categoryId = row.categoryId
  form.questionText = row.questionText
  form.questionType = row.questionType
  form.isActive = row.isActive
  form.sortOrder = row.sortOrder || 0
  form.options = (row.options || []).map(opt => ({ ...opt }))
  dialogVisible.value = true
}

async function handleDelete(row) {
  await ElMessageBox.confirm('确定要删除该问题吗？', '提示', {
    type: 'warning'
  })
  ElMessage.success('删除成功')
  loadData()
}

function addOption() {
  form.options.push({
    optionText: '',
    optionValue: 0,
    sortOrder: form.options.length
  })
}

function removeOption(index) {
  form.options.splice(index, 1)
}

function handleSubmit() {
  ElMessage.success(isEdit.value ? '更新成功' : '创建成功')
  dialogVisible.value = false
  loadData()
}
</script>
