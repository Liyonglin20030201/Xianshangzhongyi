<template>
  <div class="card-container">
    <div style="display: flex; justify-content: space-between; margin-bottom: 20px;">
      <h3 style="font-size: 18px; font-weight: 600;">
        <el-icon><User /></el-icon>
        体质类型管理
      </h3>
      <el-button type="primary" @click="handleAdd">
        <el-icon><Plus /></el-icon>
        新增体质
      </el-button>
    </div>

    <el-table :data="tableData" v-loading="loading" border stripe>
      <el-table-column prop="code" label="体质编码" width="120" />
      <el-table-column prop="name" label="体质名称" width="100" />
      <el-table-column prop="description" label="体质描述" min-width="200" show-overflow-tooltip />
      <el-table-column prop="characteristics" label="体质特征" min-width="200" show-overflow-tooltip />
      <el-table-column prop="isDefault" label="默认体质" width="100">
        <template #default="{ row }">
          <el-tag :type="row.isDefault ? 'success' : 'info'">
            {{ row.isDefault ? '是' : '否' }}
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
    :title="isEdit ? '编辑体质' : '新增体质'"
    width="600px"
    :close-on-click-modal="false"
  >
    <el-form :model="form" :rules="rules" ref="formRef" label-width="100px">
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="体质编码" prop="code">
            <el-input v-model="form.code" placeholder="请输入体质编码" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="体质名称" prop="name">
            <el-input v-model="form.name" placeholder="请输入体质名称" />
          </el-form-item>
        </el-col>
      </el-row>

      <el-form-item label="体质描述" prop="description">
        <el-input v-model="form.description" type="textarea" :rows="2" placeholder="请输入体质描述" />
      </el-form-item>

      <el-form-item label="体质特征" prop="characteristics">
        <el-input v-model="form.characteristics" type="textarea" :rows="3" placeholder="请输入体质特征" />
      </el-form-item>

      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="发病倾向" prop="tendency">
            <el-input v-model="form.tendency" type="textarea" :rows="2" placeholder="请输入发病倾向" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="适应能力" prop="adaptability">
            <el-input v-model="form.adaptability" type="textarea" :rows="2" placeholder="请输入适应能力" />
          </el-form-item>
        </el-col>
      </el-row>

      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="默认体质">
            <el-switch v-model="form.isDefault" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="排序">
            <el-input-number v-model="form.sortOrder" :min="0" />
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
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { User, Plus } from '@element-plus/icons-vue'
import { getConstitutions, createConstitution, updateConstitution, deleteConstitution } from '@/api'

const loading = ref(false)
const dialogVisible = ref(false)
const submitting = ref(false)
const isEdit = ref(false)
const formRef = ref(null)

const tableData = ref([])

const defaultForm = {
  code: '',
  name: '',
  description: '',
  characteristics: '',
  tendency: '',
  adaptability: '',
  isDefault: false,
  sortOrder: 0
}

const form = reactive({ ...defaultForm })

const rules = {
  code: [{ required: true, message: '请输入体质编码', trigger: 'blur' }],
  name: [{ required: true, message: '请输入体质名称', trigger: 'blur' }]
}

onMounted(() => {
  loadData()
})

async function loadData() {
  loading.value = true
  try {
    const res = await getConstitutions()
    tableData.value = res.data || []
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
  form.code = row.code
  form.name = row.name
  form.description = row.description || ''
  form.characteristics = row.characteristics || ''
  form.tendency = row.tendency || ''
  form.adaptability = row.adaptability || ''
  form.isDefault = row.isDefault
  form.sortOrder = row.sortOrder || 0
  dialogVisible.value = true
}

async function handleDelete(row) {
  await ElMessageBox.confirm('确定要删除该体质类型吗？', '提示', {
    type: 'warning'
  })

  try {
    await deleteConstitution(row.id)
    ElMessage.success('删除成功')
    loadData()
  } catch (error) {
    ElMessage.error('删除失败')
  }
}

async function handleSubmit() {
  const valid = await formRef.value.validate().catch(() => false)
  if (!valid) return

  submitting.value = true
  try {
    if (isEdit.value) {
      await updateConstitution(form.id, form)
      ElMessage.success('更新成功')
    } else {
      await createConstitution(form)
      ElMessage.success('创建成功')
    }
    dialogVisible.value = false
    loadData()
  } catch (error) {
    ElMessage.error(isEdit.value ? '更新失败' : '创建失败')
  } finally {
    submitting.value = false
  }
}
</script>
