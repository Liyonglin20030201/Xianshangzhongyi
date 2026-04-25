<template>
  <div class="card-container">
    <div style="display: flex; justify-content: space-between; margin-bottom: 20px;">
      <h3 style="font-size: 18px; font-weight: 600;">
        <el-icon><Setting /></el-icon>
        判定规则管理
      </h3>
      <el-button type="primary" @click="handleAdd">
        <el-icon><Plus /></el-icon>
        新增规则
      </el-button>
    </div>

    <el-form :inline="true" style="margin-bottom: 20px;">
      <el-form-item label="体质类型">
        <el-select v-model="searchConstitutionId" placeholder="全部体质" clearable @change="loadData">
          <el-option
            v-for="item in constitutions"
            :key="item.id"
            :label="item.name"
            :value="item.id"
          />
        </el-select>
      </el-form-item>
    </el-form>

    <el-table :data="tableData" v-loading="loading" border stripe>
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="ruleName" label="规则名称" width="150" />
      <el-table-column label="适用体质" width="120">
        <template #default="{ row }">
          <el-tag type="primary">{{ getConstitutionName(row.constitutionId) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="规则类型" width="100">
        <template #default="{ row }">
          <el-tag :type="row.ruleType === 'SCORE' ? 'success' : 'warning'">
            {{ row.ruleType === 'SCORE' ? '分值规则' : '逻辑规则' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="分值范围" width="120">
        <template #default="{ row }">
          {{ row.minScore }} - {{ row.maxScore }}
        </template>
      </el-table-column>
      <el-table-column prop="description" label="规则描述" min-width="200" show-overflow-tooltip />
      <el-table-column label="状态" width="80">
        <template #default="{ row }">
          <el-tag :type="row.isActive ? 'success' : 'danger'">
            {{ row.isActive ? '启用' : '禁用' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="priority" label="优先级" width="80" />
      <el-table-column label="操作" width="150" fixed="right">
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
    :title="isEdit ? '编辑规则' : '新增规则'"
    width="500px"
    :close-on-click-modal="false"
  >
    <el-form :model="form" :rules="rules" ref="formRef" label-width="100px">
      <el-form-item label="规则名称" prop="ruleName">
        <el-input v-model="form.ruleName" placeholder="请输入规则名称" />
      </el-form-item>

      <el-form-item label="适用体质" prop="constitutionId">
        <el-select v-model="form.constitutionId" placeholder="请选择体质" style="width: 100%;">
          <el-option
            v-for="item in constitutions"
            :key="item.id"
            :label="item.name"
            :value="item.id"
          />
        </el-select>
      </el-form-item>

      <el-form-item label="规则类型" prop="ruleType">
        <el-radio-group v-model="form.ruleType">
          <el-radio label="SCORE">分值规则</el-radio>
          <el-radio label="LOGIC">逻辑规则</el-radio>
        </el-radio-group>
      </el-form-item>

      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="最低分值" prop="minScore">
            <el-input-number v-model="form.minScore" :min="0" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="最高分值" prop="maxScore">
            <el-input-number v-model="form.maxScore" :min="0" />
          </el-form-item>
        </el-col>
      </el-row>

      <el-form-item label="规则描述" prop="description">
        <el-input v-model="form.description" type="textarea" :rows="2" placeholder="请输入规则描述" />
      </el-form-item>

      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="优先级" prop="priority">
            <el-input-number v-model="form.priority" :min="0" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="启用状态">
            <el-switch v-model="form.isActive" />
          </el-form-item>
        </el-col>
      </el-row>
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
import { Setting, Plus } from '@element-plus/icons-vue'
import { getRules, getConstitutions } from '@/api'

const loading = ref(false)
const dialogVisible = ref(false)
const submitting = ref(false)
const isEdit = ref(false)
const formRef = ref(null)
const constitutions = ref([])
const searchConstitutionId = ref(null)

const tableData = ref([])

const defaultForm = {
  ruleName: '',
  constitutionId: null,
  ruleType: 'SCORE',
  minScore: 0,
  maxScore: 100,
  description: '',
  priority: 0,
  isActive: true
}

const form = reactive({ ...defaultForm })

const rules = {
  ruleName: [{ required: true, message: '请输入规则名称', trigger: 'blur' }],
  constitutionId: [{ required: true, message: '请选择体质', trigger: 'change' }]
}

const constitutionMap = computed(() => {
  const map = {}
  constitutions.value.forEach(item => {
    map[item.id] = item.name
  })
  return map
})

function getConstitutionName(id) {
  return constitutionMap.value[id] || '未知'
}

onMounted(() => {
  loadConstitutions()
  loadData()
})

async function loadConstitutions() {
  try {
    const res = await getConstitutions()
    constitutions.value = res.data || []
  } catch (error) {
    console.error('加载体质列表失败', error)
  }
}

async function loadData() {
  loading.value = true
  try {
    const res = await getRules()
    let data = res.data || []
    if (searchConstitutionId.value) {
      data = data.filter(item => item.constitutionId === searchConstitutionId.value)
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
  Object.assign(form, defaultForm)
  dialogVisible.value = true
}

function handleEdit(row) {
  isEdit.value = true
  form.id = row.id
  form.ruleName = row.ruleName
  form.constitutionId = row.constitutionId
  form.ruleType = row.ruleType
  form.minScore = row.minScore
  form.maxScore = row.maxScore
  form.description = row.description || ''
  form.priority = row.priority || 0
  form.isActive = row.isActive
  dialogVisible.value = true
}

async function handleDelete(row) {
  await ElMessageBox.confirm('确定要删除该规则吗？', '提示', {
    type: 'warning'
  })
  ElMessage.success('删除成功')
  loadData()
}

function handleSubmit() {
  ElMessage.success(isEdit.value ? '更新成功' : '创建成功')
  dialogVisible.value = false
  loadData()
}
</script>
