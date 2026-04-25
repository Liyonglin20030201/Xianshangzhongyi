<template>
  <div class="card-container">
    <div style="display: flex; justify-content: space-between; margin-bottom: 20px;">
      <h3 style="font-size: 18px; font-weight: 600;">
        <el-icon><List /></el-icon>
        用户记录管理
      </h3>
      <el-button @click="loadData">
        <el-icon><Refresh /></el-icon>
        刷新
      </el-button>
    </div>

    <el-table :data="tableData" v-loading="loading" border stripe>
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="userName" label="用户名" width="120">
        <template #default="{ row }">
          {{ row.userName || '匿名用户' }}
        </template>
      </el-table-column>
      <el-table-column label="年龄/性别" width="120">
        <template #default="{ row }">
          <span v-if="row.age">{{ row.age }}岁</span>
          <span v-if="row.gender"> / {{ row.gender }}</span>
        </template>
      </el-table-column>
      <el-table-column label="主要体质" width="120">
        <template #default="{ row }">
          <el-tag type="primary" v-if="row.primaryConstitution">
            {{ row.primaryConstitution.name }}
          </el-tag>
          <span v-else>-</span>
        </template>
      </el-table-column>
      <el-table-column label="兼夹体质" width="150">
        <template #default="{ row }">
          <span v-if="row.secondaryConstitutionIds">
            <el-tag type="info" size="small" style="margin-right: 5px;" v-for="id in row.secondaryConstitutionIds.split(',')" :key="id">
              {{ getConstitutionName(id) }}
            </el-tag>
          </span>
          <span v-else>-</span>
        </template>
      </el-table-column>
      <el-table-column prop="totalScore" label="总分" width="80" />
      <el-table-column prop="createTime" label="创建时间" width="180">
        <template #default="{ row }">
          {{ formatTime(row.createTime) }}
        </template>
      </el-table-column>
      <el-table-column label="操作" width="150" fixed="right">
        <template #default="{ row }">
          <div class="table-action">
            <el-button type="primary" link @click="handleView(row)">查看</el-button>
            <el-button type="danger" link @click="handleDelete(row)">删除</el-button>
          </div>
        </template>
      </el-table-column>
    </el-table>

    <el-pagination
      v-model:current-page="currentPage"
      v-model:page-size="pageSize"
      :page-sizes="[10, 20, 50, 100]"
      :total="total"
      layout="total, sizes, prev, pager, next, jumper"
      style="margin-top: 20px; text-align: right;"
      @size-change="loadData"
      @current-change="loadData"
    />
  </div>

  <el-dialog v-model="detailVisible" title="记录详情" width="700px">
    <div v-if="currentRecord">
      <el-descriptions :column="2" border style="margin-bottom: 20px;">
        <el-descriptions-item label="用户名">{{ currentRecord.userName || '匿名用户' }}</el-descriptions-item>
        <el-descriptions-item label="年龄/性别">
          {{ currentRecord.age || '-' }}岁 / {{ currentRecord.gender || '-' }}
        </el-descriptions-item>
        <el-descriptions-item label="主要体质">
          <el-tag type="primary">{{ currentRecord.primaryConstitution?.name || '-' }}</el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="总分">{{ currentRecord.totalScore }}</el-descriptions-item>
        <el-descriptions-item label="提交时间" :span="2">
          {{ formatTime(currentRecord.createTime) }}
        </el-descriptions-item>
      </el-descriptions>

      <el-divider>体质报告</el-divider>
      <div style="white-space: pre-wrap; background: #f5f7fa; padding: 15px; border-radius: 8px; max-height: 400px; overflow-y: auto;">
        {{ currentRecord.reportContent || '暂无报告内容' }}
      </div>
    </div>
  </el-dialog>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { List, Refresh } from '@element-plus/icons-vue'
import dayjs from 'dayjs'
import { getRecords, deleteRecord, getConstitutions } from '@/api'

const loading = ref(false)
const detailVisible = ref(false)
const currentRecord = ref(null)
const constitutions = ref([])

const tableData = ref([])
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(0)

const constitutionMap = computed(() => {
  const map = {}
  constitutions.value.forEach(item => {
    map[item.id] = item.name
    map[item.id.toString()] = item.name
  })
  return map
})

function getConstitutionName(id) {
  return constitutionMap.value[id] || '未知'
}

function formatTime(time) {
  return time ? dayjs(time).format('YYYY-MM-DD HH:mm:ss') : '-'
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
    const res = await getRecords({
      page: currentPage.value - 1,
      size: pageSize.value
    })
    tableData.value = res.data?.content || []
    total.value = res.data?.totalElements || 0
  } catch (error) {
    ElMessage.error('加载数据失败')
  } finally {
    loading.value = false
  }
}

function handleView(row) {
  currentRecord.value = row
  detailVisible.value = true
}

async function handleDelete(row) {
  await ElMessageBox.confirm('确定要删除该记录吗？', '提示', {
    type: 'warning'
  })

  try {
    await deleteRecord(row.id)
    ElMessage.success('删除成功')
    loadData()
  } catch (error) {
    ElMessage.error('删除失败')
  }
}
</script>
