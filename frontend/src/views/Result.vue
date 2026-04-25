<template>
  <div class="page-container">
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

      <div v-if="resultData" class="result-card">
        <div style="font-size: 14px; opacity: 0.9; margin-bottom: 10px;">
          <el-icon><Medal /></el-icon>
          您的体质判定结果
        </div>
        
        <div class="constitution-name">
          <el-tag 
            :style="{ 
              background: primaryConstitution?.color + '20', 
              color: primaryConstitution?.color,
              borderColor: primaryConstitution?.color,
              fontSize: '18px',
              padding: '8px 20px'
            }"
          >
            {{ primaryConstitution?.name }}
          </el-tag>
        </div>
        
        <div class="constitution-desc">
          {{ primaryConstitution?.description }}
        </div>

        <div v-if="secondaryConstitutions?.length > 0" style="margin-top: 25px;">
          <div style="font-size: 14px; opacity: 0.85; margin-bottom: 12px;">
            <el-icon><InfoFilled /></el-icon>
            兼夹体质：
          </div>
          <div class="constitution-list">
            <el-tag
              v-for="item in secondaryConstitutions"
              :key="item.code"
              :style="{ 
                background: item.color + '20', 
                color: item.color,
                borderColor: item.color
              }"
              size="large"
              class="constitution-tag"
            >
              {{ item.name }}
              <el-tag 
                size="small" 
                style="margin-left: 8px; background: #fff; color: #667eea;"
              >
                +{{ item.score }}分
              </el-tag>
            </el-tag>
          </div>
        </div>
      </div>

      <el-card shadow="hover" style="margin-bottom: 20px;" v-if="resultData">
        <template #header>
          <div style="display: flex; justify-content: space-between; align-items: center;">
            <span style="font-size: 18px; font-weight: 600; color: #667eea;">
              <el-icon><DataAnalysis /></el-icon>
              体质分数分析
            </span>
            <span style="font-size: 14px; color: #909399;">
              总得分：{{ resultData.totalScore }} 分
            </span>
          </div>
        </template>

        <el-row :gutter="30">
          <el-col :span="10">
            <h4 style="margin-bottom: 15px; color: #606266;">九种体质得分排名</h4>
            <div
              v-for="(item, index) in constitutionComparison"
              :key="item.code"
              style="margin-bottom: 12px;"
            >
              <div style="display: flex; justify-content: space-between; margin-bottom: 5px;">
                <span style="font-size: 13px;">
                  <el-tag 
                    size="small"
                    v-if="index === 0"
                    type="danger"
                  >
                    第{{ index + 1 }}名
                  </el-tag>
                  <el-tag 
                    size="small"
                    v-else-if="index < 3"
                    type="warning"
                  >
                    第{{ index + 1 }}名
                  </el-tag>
                  <span v-else style="color: #909399;">第{{ index + 1 }}名</span>
                  <span style="margin-left: 8px;">{{ item.name }}</span>
                </span>
                <span style="font-weight: 600; color: #606266;">
                  {{ item.score }} 分
                  <el-tag 
                    v-if="item.score > 0"
                    :style="{ 
                      background: item.color + '15', 
                      color: item.color,
                      borderColor: item.color,
                      marginLeft: '5px'
                    }"
                    size="small"
                  >
                    {{ item.level.level }}
                  </el-tag>
                </span>
              </div>
              <el-progress
                :percentage="Math.min((item.score / maxScore) * 100, 100)"
                :stroke-width="10"
                :color="item.color"
                :show-text="false"
              />
            </div>
          </el-col>

          <el-col :span="14">
            <h4 style="margin-bottom: 15px; color: #606266;">主要体质详情</h4>
            <el-descriptions :column="1" border size="small">
              <el-descriptions-item label="体质特征">
                {{ primaryConstitution?.characteristics }}
              </el-descriptions-item>
              <el-descriptions-item label="发病倾向">
                {{ primaryConstitution?.tendency }}
              </el-descriptions-item>
              <el-descriptions-item label="适应能力">
                {{ primaryConstitution?.adaptability }}
              </el-descriptions-item>
              <el-descriptions-item label="养生建议">
                <span style="color: #67c23a;">
                  <el-icon><CircleCheck /></el-icon>
                  {{ primaryConstitution?.suggestion }}
                </span>
              </el-descriptions-item>
            </el-descriptions>
          </el-col>
        </el-row>
      </el-card>

      <el-card shadow="hover" v-if="resultData?.therapies?.length > 0">
        <template #header>
          <div style="display: flex; justify-content: space-between; align-items: center;">
            <div>
              <span style="font-size: 18px; font-weight: 600; color: #67c23a;">
                <el-icon><KnifeFork /></el-icon>
                食疗推荐方案
              </span>
              <span style="font-size: 14px; color: #909399; margin-left: 15px;">
                根据您的体质类型，为您推荐以下食疗方
              </span>
            </div>
            <el-tag type="success">{{ resultData.therapies.length }} 个推荐方案</el-tag>
          </div>
        </template>

        <div
          v-for="(therapy, index) in resultData.therapies"
          :key="therapy.id"
          class="diet-card"
        >
          <div style="display: flex; justify-content: space-between; align-items: flex-start; margin-bottom: 15px;">
            <div class="diet-name">
              <el-tag 
                type="danger" 
                size="small"
                style="margin-right: 10px;"
              >
                推荐 {{ index + 1 }}
              </el-tag>
              {{ therapy.name }}
            </div>
            <el-tag 
              v-if="therapy.constitutionCode"
              :style="{ 
                background: getConstitutionColor(therapy.constitutionCode) + '20', 
                color: getConstitutionColor(therapy.constitutionCode),
                borderColor: getConstitutionColor(therapy.constitutionCode)
              }"
              size="small"
            >
              适合 {{ getConstitutionName(therapy.constitutionCode) }}
            </el-tag>
          </div>

          <el-row :gutter="20">
            <el-col :span="12">
              <div class="diet-section">
                <div class="section-title" style="color: #e6a23c;">
                  <el-icon><ShoppingCart /></el-icon>
                  食材清单
                </div>
                <div class="section-content">{{ therapy.ingredients }}</div>
              </div>
            </el-col>
            <el-col :span="12">
              <div class="diet-section">
                <div class="section-title" style="color: #67c23a;">
                  <el-icon><Promotion /></el-icon>
                  功效
                </div>
                <div class="section-content">{{ therapy.effect }}</div>
              </div>
            </el-col>
          </el-row>

          <el-divider />

          <div class="diet-section">
            <div class="section-title" style="color: #409eff;">
              <el-icon><List /></el-icon>
              做法步骤
            </div>
            <div class="section-content" style="white-space: pre-line; line-height: 2;">
              {{ therapy.method }}
            </div>
          </div>

          <el-row :gutter="20" v-if="therapy.suitableCrowd || therapy.taboo" style="margin-top: 15px;">
            <el-col :span="12" v-if="therapy.suitableCrowd">
              <div class="diet-section">
                <div class="section-title" style="color: #67c23a;">
                  <el-icon><UserFilled /></el-icon>
                  适宜人群
                </div>
                <div class="section-content" style="color: #67c23a;">
                  {{ therapy.suitableCrowd }}
                </div>
              </div>
            </el-col>
            <el-col :span="12" v-if="therapy.taboo">
              <div class="diet-section">
                <div class="section-title" style="color: #f56c6c;">
                  <el-icon><WarningFilled /></el-icon>
                  注意禁忌
                </div>
                <div class="section-content" style="color: #f56c6c;">
                  {{ therapy.taboo }}
                </div>
              </div>
            </el-col>
          </el-row>
        </div>
      </el-card>

      <el-card shadow="hover" v-else-if="resultData">
        <el-empty description="暂无食疗推荐数据">
          <el-button type="primary" @click="goHome">返回首页</el-button>
        </el-empty>
      </el-card>

      <el-card shadow="hover" style="margin-top: 20px;" v-if="resultData?.report">
        <template #header>
          <span style="font-size: 16px; font-weight: 600;">
            <el-icon><Document /></el-icon>
            完整体质报告
          </span>
          <el-button 
            type="primary" 
            link 
            style="float: right;"
            @click="copyReport"
          >
            <el-icon><CopyDocument /></el-icon>
            复制报告
          </el-button>
        </template>
        <div style="
          white-space: pre-wrap; 
          background: linear-gradient(135deg, #f5f7fa 0%, #e4e7ed 100%);
          padding: 20px; 
          border-radius: 8px;
          font-family: '楷体', 'KaiTi', serif;
          font-size: 15px;
          line-height: 2;
          color: #303133;
        ">
          {{ resultData.report }}
        </div>
      </el-card>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import {
  House,
  Refresh,
  Medal,
  InfoFilled,
  DataAnalysis,
  KnifeFork,
  ShoppingCart,
  Promotion,
  List,
  UserFilled,
  WarningFilled,
  Document,
  CopyDocument,
  CircleCheck
} from '@element-plus/icons-vue'
import { CONSTITUTION_TYPES, getConstitutionById } from '@/data/constitutionTypes'
import { getConstitutionComparison } from '@/utils/judgmentEngine'

const route = useRoute()
const router = useRouter()

const resultData = ref(null)

const primaryConstitution = computed(() => {
  if (!resultData.value?.analysisResult?.primaryConstitution) return null
  return resultData.value.analysisResult.primaryConstitution
})

const secondaryConstitutions = computed(() => {
  if (!resultData.value?.analysisResult?.secondaryConstitutions) return []
  return resultData.value.analysisResult.secondaryConstitutions
})

const constitutionComparison = computed(() => {
  if (!resultData.value?.scores) return []
  return getConstitutionComparison(resultData.value.scores)
})

const maxScore = computed(() => {
  if (!constitutionComparison.value.length) return 100
  return Math.max(...constitutionComparison.value.map(c => c.score), 50)
})

function getConstitutionName(code) {
  return CONSTITUTION_TYPES[code]?.name || code
}

function getConstitutionColor(code) {
  return CONSTITUTION_TYPES[code]?.color || '#909399'
}

function goHome() {
  router.push('/')
}

function doAgain() {
  router.push('/questionnaire')
}

async function copyReport() {
  if (!resultData.value?.report) return
  
  try {
    await navigator.clipboard.writeText(resultData.value.report)
    ElMessage.success('报告已复制到剪贴板')
  } catch (error) {
    ElMessage.error('复制失败，请手动选择复制')
  }
}

onMounted(() => {
  const recordId = route.params.recordId
  
  if (recordId === 'local') {
    const savedResult = localStorage.getItem('lastConstitutionResult')
    if (savedResult) {
      try {
        resultData.value = JSON.parse(savedResult)
        console.log('加载本地结果数据:', resultData.value)
      } catch (e) {
        ElMessage.error('加载结果失败')
        router.push('/questionnaire')
      }
    } else {
      ElMessage.warning('未找到测评结果，请先完成问卷')
      router.push('/questionnaire')
    }
  } else {
    ElMessage.warning('请使用本地结果页面')
    router.push('/questionnaire')
  }
})
</script>
