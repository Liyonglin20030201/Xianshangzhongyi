<template>
  <div class="page-container" v-loading="loading">
    <div class="questionnaire-container">
      <div style="text-align: center; margin-bottom: 20px;">
        <el-button type="primary" @click="goHome" style="margin-right: 10px;">
          <el-icon><House /></el-icon>
          返回首页
        </el-button>
        <el-button @click="doAgain">
          <el-icon><Refresh /></el-icon>
          重新测评
        </el-button>
      </div>

      <div v-if="result" class="result-card">
        <div style="font-size: 14px; opacity: 0.8; margin-bottom: 10px;">
          您的体质类型是
        </div>
        <div class="constitution-name">
          <el-icon :size="36" style="vertical-align: middle; margin-right: 10px;">
            <Medal />
          </el-icon>
          {{ result.primaryConstitution?.name }}
        </div>
        <div class="constitution-desc">
          {{ result.primaryConstitution?.description }}
        </div>

        <div v-if="result.secondaryConstitutions?.length > 0" style="margin-top: 25px;">
          <div style="font-size: 14px; opacity: 0.8; margin-bottom: 10px;">
            兼夹体质：
          </div>
          <div class="constitution-list">
            <span
              v-for="item in result.secondaryConstitutions"
              :key="item.id"
              style="background: rgba(255, 255, 255, 0.3); color: #fff;"
              class="constitution-tag"
            >
              {{ item.name }}
            </span>
          </div>
        </div>
      </div>

      <el-card shadow="hover" style="margin-bottom: 20px;" v-if="result">
        <template #header>
          <span style="font-size: 18px; font-weight: 600; color: #667eea;">
            <el-icon><InfoFilled /></el-icon>
            体质详情
          </span>
        </template>

        <el-descriptions :column="1" border>
          <el-descriptions-item label="体质特征">
            {{ result.primaryConstitution?.characteristics }}
          </el-descriptions-item>
          <el-descriptions-item label="发病倾向">
            {{ result.primaryConstitution?.tendency }}
          </el-descriptions-item>
          <el-descriptions-item label="适应能力">
            {{ result.primaryConstitution?.adaptability }}
          </el-descriptions-item>
        </el-descriptions>
      </el-card>

      <el-card shadow="hover" v-if="result?.dietTherapies?.length > 0">
        <template #header>
          <span style="font-size: 18px; font-weight: 600; color: #67c23a;">
            <el-icon><KnifeFork /></el-icon>
            食疗推荐
          </span>
          <span style="font-size: 14px; color: #909399; margin-left: 10px;">
            根据您的体质类型，为您推荐以下食疗方
          </span>
        </template>

        <div
          v-for="therapy in result.dietTherapies"
          :key="therapy.id"
          class="diet-card"
        >
          <div class="diet-name">{{ therapy.name }}</div>

          <el-row :gutter="20">
            <el-col :span="12">
              <div class="diet-section">
                <div class="section-title">
                  <el-icon><ShoppingCart /></el-icon>
                  食材清单
                </div>
                <div class="section-content">{{ therapy.ingredients }}</div>
              </div>
            </el-col>
            <el-col :span="12">
              <div class="diet-section">
                <div class="section-title">
                  <el-icon><Promotion /></el-icon>
                  功效
                </div>
                <div class="section-content">{{ therapy.effect }}</div>
              </div>
            </el-col>
          </el-row>

          <div class="diet-section">
            <div class="section-title">
              <el-icon><List /></el-icon>
              做法
            </div>
            <div class="section-content" style="white-space: pre-line;">{{ therapy.method }}</div>
          </div>

          <el-row :gutter="20" v-if="therapy.suitableCrowd || therapy.taboo">
            <el-col :span="12" v-if="therapy.suitableCrowd">
              <div class="diet-section">
                <div class="section-title" style="color: #67c23a;">
                  <el-icon><User /></el-icon>
                  适宜人群
                </div>
                <div class="section-content">{{ therapy.suitableCrowd }}</div>
              </div>
            </el-col>
            <el-col :span="12" v-if="therapy.taboo">
              <div class="diet-section">
                <div class="section-title" style="color: #f56c6c;">
                  <el-icon><Warning /></el-icon>
                  禁忌
                </div>
                <div class="section-content">{{ therapy.taboo }}</div>
              </div>
            </el-col>
          </el-row>
        </div>
      </el-card>

      <el-card shadow="hover" v-else-if="result">
        <el-empty description="暂无食疗推荐数据，管理员可在后台添加">
          <el-button type="primary" @click="goHome">返回首页</el-button>
        </el-empty>
      </el-card>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import {
  House,
  Refresh,
  Medal,
  InfoFilled,
  KnifeFork,
  ShoppingCart,
  Promotion,
  List,
  User,
  Warning
} from '@element-plus/icons-vue'
import { getRecordById } from '@/api'

const route = useRoute()
const router = useRouter()

const loading = ref(true)
const result = ref(null)

onMounted(() => {
  const recordId = route.params.recordId
  if (recordId) {
    loadResult(recordId)
  }
})

async function loadResult(recordId) {
  try {
    const res = await getRecordById(recordId)
    result.value = res.data
  } catch (error) {
    ElMessage.error('加载结果失败')
  } finally {
    loading.value = false
  }
}

function goHome() {
  router.push('/')
}

function doAgain() {
  router.push('/questionnaire')
}
</script>
