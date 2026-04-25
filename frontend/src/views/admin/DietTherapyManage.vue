<template>
  <div class="card-container">
    <div style="display: flex; justify-content: space-between; margin-bottom: 20px;">
      <h3 style="font-size: 18px; font-weight: 600;">
        <el-icon><KnifeFork /></el-icon>
        食疗方管理
      </h3>
      <el-button type="primary" @click="handleAdd">
        <el-icon><Plus /></el-icon>
        新增食疗方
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
      <el-table-column prop="name" label="食疗方名称" width="150" />
      <el-table-column label="适用体质" width="120">
        <template #default="{ row }">
          <el-tag type="primary">{{ getConstitutionName(row.constitutionId) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="ingredients" label="食材清单" min-width="200" show-overflow-tooltip />
      <el-table-column prop="effect" label="功效" min-width="150" show-overflow-tooltip />
      <el-table-column prop="isRecommended" label="推荐" width="80">
        <template #default="{ row }">
          <el-tag :type="row.isRecommended ? 'success' : 'info'">
            {{ row.isRecommended ? '是' : '否' }}
          </el-tag>
        </template>
      </el-table-column>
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
    :title="isEdit ? '编辑食疗方' : '新增食疗方'"
    width="700px"
    :close-on-click-modal="false"
  >
    <el-form :model="form" :rules="rules" ref="formRef" label-width="100px">
      <el-row :gutter="20">
        <el-col :span="16">
          <el-form-item label="食疗方名称" prop="name">
            <el-input v-model="form.name" placeholder="请输入食疗方名称" />
          </el-form-item>
        </el-col>
        <el-col :span="8">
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
        </el-col>
      </el-row>

      <el-form-item label="图片URL">
        <el-input v-model="form.imageUrl" placeholder="请输入图片URL（选填）" />
      </el-form-item>

      <el-form-item label="食材清单" prop="ingredients">
        <el-input v-model="form.ingredients" type="textarea" :rows="2" placeholder="请输入食材清单" />
      </el-form-item>

      <el-form-item label="做法" prop="method">
        <el-input v-model="form.method" type="textarea" :rows="4" placeholder="请输入做法步骤" />
      </el-form-item>

      <el-form-item label="功效" prop="effect">
        <el-input v-model="form.effect" type="textarea" :rows="2" placeholder="请输入功效说明" />
      </el-form-item>

      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="适宜人群">
            <el-input v-model="form.suitableCrowd" placeholder="请输入适宜人群" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="禁忌">
            <el-input v-model="form.taboo" placeholder="请输入禁忌说明" />
          </el-form-item>
        </el-col>
      </el-row>

      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="是否推荐">
            <el-switch v-model="form.isRecommended" />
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
import { ref, reactive, computed, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { KnifeFork, Plus } from '@element-plus/icons-vue'
import { 
  getDietTherapies, 
  getDietTherapiesByConstitution,
  createDietTherapy, 
  updateDietTherapy, 
  deleteDietTherapy,
  getConstitutions
} from '@/api'

const loading = ref(false)
const dialogVisible = ref(false)
const submitting = ref(false)
const isEdit = ref(false)
const formRef = ref(null)
const constitutions = ref([])
const searchConstitutionId = ref(null)

const tableData = ref([])

const defaultForm = {
  name: '',
  constitutionId: null,
  imageUrl: '',
  ingredients: '',
  method: '',
  effect: '',
  suitableCrowd: '',
  taboo: '',
  isRecommended: false,
  sortOrder: 0
}

const form = reactive({ ...defaultForm })

const rules = {
  name: [{ required: true, message: '请输入食疗方名称', trigger: 'blur' }],
  constitutionId: [{ required: true, message: '请选择适用体质', trigger: 'change' }],
  ingredients: [{ required: true, message: '请输入食材清单', trigger: 'blur' }],
  method: [{ required: true, message: '请输入做法', trigger: 'blur' }],
  effect: [{ required: true, message: '请输入功效', trigger: 'blur' }]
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
    let res
    if (searchConstitutionId.value) {
      res = await getDietTherapiesByConstitution(searchConstitutionId.value)
    } else {
      res = await getDietTherapies()
    }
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
  form.name = row.name
  form.constitutionId = row.constitutionId
  form.imageUrl = row.imageUrl || ''
  form.ingredients = row.ingredients || ''
  form.method = row.method || ''
  form.effect = row.effect || ''
  form.suitableCrowd = row.suitableCrowd || ''
  form.taboo = row.taboo || ''
  form.isRecommended = row.isRecommended
  form.sortOrder = row.sortOrder || 0
  dialogVisible.value = true
}

async function handleDelete(row) {
  await ElMessageBox.confirm('确定要删除该食疗方吗？', '提示', {
    type: 'warning'
  })

  try {
    await deleteDietTherapy(row.id)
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
      await updateDietTherapy(form.id, form)
      ElMessage.success('更新成功')
    } else {
      await createDietTherapy(form)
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
