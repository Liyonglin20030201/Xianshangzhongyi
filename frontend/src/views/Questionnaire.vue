<template>
  <div class="page-container">
    <div class="questionnaire-container">
      <el-card shadow="hover" style="margin-bottom: 20px;">
        <template #header>
          <div style="display: flex; justify-content: space-between; align-items: center;">
            <span style="font-size: 18px; font-weight: 600;">
              <el-icon><Document /></el-icon>
              中医体质辨识问卷 - 望闻问切四诊合参
            </span>
            <el-button type="text" @click="goHome">
              <el-icon><Back /></el-icon>
              返回首页
            </el-button>
          </div>
        </template>

        <el-alert type="info" show-icon style="margin-bottom: 20px;">
          <template #title>
            望闻问切四诊说明
          </template>
          <p>
            <strong>望诊</strong>：观察舌象、面色、形体等；
            <strong>闻诊</strong>：听声音、嗅气味；
            <strong>问诊</strong>：询问症状、生活习惯；
            <strong>切诊</strong>：自我感觉的身体状态。
            请根据您的实际情况选择最符合的选项。
          </p>
        </el-alert>

        <el-form :model="userForm" label-width="80px" style="margin-bottom: 30px;">
          <el-row :gutter="20">
            <el-col :span="8">
              <el-form-item label="姓名">
                <el-input v-model="userForm.userName" placeholder="请输入姓名（选填）" />
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="年龄">
                <el-input-number v-model="userForm.age" :min="0" :max="150" placeholder="年龄" />
              </el-form-item>
            </el-col>
            <el-col :span="8">
              <el-form-item label="性别">
                <el-radio-group v-model="userForm.gender">
                  <el-radio label="男">男</el-radio>
                  <el-radio label="女">女</el-radio>
                </el-radio-group>
              </el-form-item>
            </el-col>
          </el-row>
        </el-form>

        <el-steps :active="currentStep" align-center style="margin-bottom: 30px;">
          <el-step
            v-for="(category, index) in questionnaireData.categories"
            :key="category.id"
            :title="category.name"
            :description="category.description"
          >
            <template #icon>
              <el-icon v-if="isStepComplete(index)" color="#67c23a"><Check /></el-icon>
              <el-icon v-else-if="index === currentStep" color="#409eff">
                <component :is="getCategoryIcon(category.id)" />
              </el-icon>
              <el-icon v-else>
                <component :is="getCategoryIcon(category.id)" />
              </el-icon>
            </template>
          </el-step>
        </el-steps>

        <div style="text-align: center; margin-bottom: 15px;">
          <el-progress 
            :percentage="progressPercent" 
            :stroke-width="8"
            :color="progressColor"
          />
          <span style="color: #909399; font-size: 12px;">
            已完成 {{ answeredCount }} / {{ totalQuestions }} 题
          </span>
        </div>
      </el-card>

      <div v-if="currentCategory" class="step-card">
        <div style="display: flex; align-items: center; margin-bottom: 20px;">
          <div 
            style="
              width: 50px; 
              height: 50px; 
              background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
              border-radius: 12px;
              display: flex;
              align-items: center;
              justify-content: center;
              margin-right: 15px;
            "
          >
            <el-icon :size="28" color="#fff">
              <component :is="getCategoryIcon(currentCategory.id)" />
            </el-icon>
          </div>
          <div>
            <h3 style="margin: 0; color: #667eea; font-size: 22px;">
              {{ currentCategory.name }}
            </h3>
            <p style="margin: 5px 0 0 0; color: #909399; font-size: 14px;">
              {{ currentCategory.description }}
            </p>
          </div>
        </div>

        <el-divider />

        <div
          v-for="(question, qIndex) in currentCategory.questions"
          :key="question.id"
          class="question-card"
        >
          <div class="question-title">
            <el-tag type="primary" style="margin-right: 10px;">
              {{ currentStep + 1 }}-{{ qIndex + 1 }}
            </el-tag>
            {{ question.text }}
            <span v-if="question.type === 'multi'" style="color: #e6a23c; font-size: 12px; margin-left: 10px;">
              （可多选）
            </span>
          </div>

          <div v-if="question.type === 'single'">
            <div
              v-for="option in question.options"
              :key="option.id"
              class="option-item"
              :class="{ selected: isSelected(question.id, option.id) }"
              @click="selectSingle(question.id, option)"
            >
              <span class="option-label">{{ getOptionLabel(question.options.indexOf(option)) }}</span>
              {{ option.text }}
            </div>
          </div>

          <div v-else-if="question.type === 'multi'">
            <div
              v-for="option in question.options"
              :key="option.id"
              class="option-item"
              :class="{ selected: isMultiSelected(question.id, option.id) }"
              @click="toggleMulti(question.id, option)"
            >
              <el-checkbox :model-value="isMultiSelected(question.id, option.id)" />
              <span class="option-label">{{ getOptionLabel(question.options.indexOf(option)) }}</span>
              {{ option.text }}
            </div>
          </div>

          <div v-if="isSelected(question.id) || isMultiHasSelection(question.id)" style="margin-top: 10px; padding: 8px 12px; background: #f0f9eb; border-radius: 6px; display: flex; align-items: center; flex-wrap: wrap; gap: 8px;">
            <span style="color: #67c23a; font-size: 12px;"><el-icon><InfoFilled /></el-icon> 影响体质：</span>
            <el-tag 
              v-for="(score, code) in getSelectedScores(question.id)" 
              :key="code"
              size="small"
              :style="{ background: getConstitutionColor(code) + '20', color: getConstitutionColor(code), borderColor: getConstitutionColor(code) }"
            >
              {{ getConstitutionName(code) }} +{{ score }}分
            </el-tag>
          </div>
        </div>

        <div style="display: flex; justify-content: space-between; align-items: center; margin-top: 30px;">
          <el-button
            :disabled="currentStep === 0"
            size="large"
            @click="prevStep"
          >
            <el-icon><ArrowLeft /></el-icon>
            上一步（{{ questionnaireData.categories[currentStep - 1]?.name }}）
          </el-button>

          <div v-if="currentStep < questionnaireData.categories.length - 1">
            <el-button
              type="primary"
              size="large"
              @click="nextStep"
            >
              下一步（{{ questionnaireData.categories[currentStep + 1]?.name }}）
              <el-icon><ArrowRight /></el-icon>
            </el-button>
          </div>
          <div v-else>
            <el-button
              type="primary"
              size="large"
              :loading="analyzing"
              @click="analyzeAndSubmit"
            >
              <el-icon><DataAnalysis /></el-icon>
              分析体质并查看结果
            </el-button>
          </div>
        </div>
      </div>
    </div>

    <el-dialog 
      v-model="analyzingDialog" 
      title="正在进行体质分析..." 
      width="500px" 
      :close-on-click-modal="false"
      :show-close="false"
    >
      <div style="text-align: center; padding: 20px;">
        <el-icon class="is-loading" :size="60" color="#667eea" style="margin-bottom: 20px;">
          <Loading />
        </el-icon>
        
        <div style="margin-bottom: 20px;">
          <el-progress :percentage="analysisProgress" :stroke-width="10" />
        </div>

        <p style="color: #606266; font-size: 14px; margin-bottom: 10px;">
          {{ analysisMessage }}
        </p>

        <div style="display: flex; justify-content: center; gap: 10px; flex-wrap: wrap;">
          <el-tag 
            v-for="(item, index) in analysisSteps" 
            :key="index"
            :type="analysisStepStatus[index] || 'info'"
            size="small"
          >
            <el-icon v-if="analysisStepStatus[index] === 'success'"><Check /></el-icon>
            <el-icon v-else-if="analysisStepStatus[index] === 'warning'" class="is-loading"><Loading /></el-icon>
            {{ item }}
          </el-tag>
        </div>
      </div>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, computed, onMounted, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { 
  Document, 
  Back, 
  Check,
  View,
  Microphone,
  ChatDotSquare,
  Hand,
  ArrowLeft,
  ArrowRight,
  DataAnalysis,
  Loading,
  InfoFilled
} from '@element-plus/icons-vue'
import { QUESTIONNAIRE_DATA } from '@/data/questionnaireData'
import { CONSTITUTION_TYPES } from '@/data/constitutionTypes'
import { calculateScores, analyzeConstitution, generateReport } from '@/utils/judgmentEngine'
import { getRecommendedTherapies } from '@/data/dietTherapies'

const router = useRouter()

const questionnaireData = ref(QUESTIONNAIRE_DATA)
const currentStep = ref(0)
const analyzing = ref(false)
const analyzingDialog = ref(false)
const analysisProgress = ref(0)
const analysisMessage = ref('正在收集您的答题数据...')
const analysisSteps = [
  '收集答题数据',
  '计算体质分数',
  '判定主要体质',
  '分析兼夹体质',
  '匹配食疗方案',
  '生成体质报告'
]
const analysisStepStatus = reactive([])

const userForm = ref({
  userName: '',
  age: null,
  gender: ''
})

const answers = ref({})

const currentCategory = computed(() => {
  return questionnaireData.value.categories[currentStep.value] || null
})

const totalQuestions = computed(() => {
  let count = 0
  for (const category of questionnaireData.value.categories) {
    count += category.questions.length
  }
  return count
})

const answeredCount = computed(() => {
  return Object.keys(answers.value).length
})

const progressPercent = computed(() => {
  if (totalQuestions.value === 0) return 0
  return Math.round((answeredCount.value / totalQuestions.value) * 100)
})

const progressColor = computed(() => {
  if (progressPercent.value >= 100) return '#67c23a'
  if (progressPercent.value >= 50) return '#409eff'
  return '#e6a23c'
})

const iconMap = {
  'WANG': View,
  'WEN': Microphone,
  'WEN_ZHEN': ChatDotSquare,
  'QIE': Hand
}

function getCategoryIcon(categoryId) {
  return iconMap[categoryId] || Document
}

function getOptionLabel(index) {
  return String.fromCharCode(65 + index) + '.'
}

function isStepComplete(stepIndex) {
  const category = questionnaireData.value.categories[stepIndex]
  if (!category) return false
  for (const question of category.questions) {
    if (!answers.value[question.id]) {
      return false
    }
  }
  return true
}

function isSelected(questionId, optionId) {
  const answer = answers.value[questionId]
  return answer && answer.optionId === optionId
}

function isMultiSelected(questionId, optionId) {
  const answer = answers.value[questionId]
  return answer && answer.optionIds && answer.optionIds.includes(optionId)
}

function isMultiHasSelection(questionId) {
  const answer = answers.value[questionId]
  return answer && answer.optionIds && answer.optionIds.length > 0
}

function getSelectedScores(questionId) {
  const answer = answers.value[questionId]
  if (!answer) return {}
  return answer.scores || {}
}

function getConstitutionName(code) {
  return CONSTITUTION_TYPES[code]?.name || code
}

function getConstitutionColor(code) {
  return CONSTITUTION_TYPES[code]?.color || '#909399'
}

function selectSingle(questionId, option) {
  answers.value[questionId] = {
    questionId,
    optionId: option.id,
    scores: { ...option.scores }
  }
}

function toggleMulti(questionId, option) {
  let answer = answers.value[questionId]
  
  if (!answer) {
    answer = {
      questionId,
      optionIds: [],
      scores: {}
    }
    answers.value[questionId] = answer
  }

  const index = answer.optionIds.indexOf(option.id)
  
  if (index > -1) {
    answer.optionIds.splice(index, 1)
    for (const [code, score] of Object.entries(option.scores)) {
      answer.scores[code] = (answer.scores[code] || 0) - score
      if (answer.scores[code] <= 0) {
        delete answer.scores[code]
      }
    }
    if (answer.optionIds.length === 0) {
      delete answers.value[questionId]
    }
  } else {
    answer.optionIds.push(option.id)
    for (const [code, score] of Object.entries(option.scores)) {
      answer.scores[code] = (answer.scores[code] || 0) + score
    }
  }
}

function prevStep() {
  if (currentStep.value > 0) {
    currentStep.value--
  }
}

function nextStep() {
  if (!currentCategory.value) return

  for (const question of currentCategory.value.questions) {
    if (!answers.value[question.id]) {
      ElMessage.warning(`请完成 "${question.text}" 这道题`)
      return
    }
  }

  if (currentStep.value < questionnaireData.value.categories.length - 1) {
    currentStep.value++
  }
}

async function simulateAnalysis() {
  analysisProgress.value = 0
  analysisStepStatus.length = 0
  
  for (let i = 0; i < analysisSteps.length; i++) {
    analysisStepStatus[i] = 'warning'
    analysisMessage.value = `正在${analysisSteps[i]}...`
    analysisProgress.value = (i + 1) * (100 / analysisSteps.length)
    
    await new Promise(resolve => setTimeout(resolve, 600))
    
    analysisStepStatus[i] = 'success'
  }
  
  analysisProgress.value = 100
  analysisMessage.value = '体质分析完成！'
}

async function analyzeAndSubmit() {
  if (!currentCategory.value) return

  for (const question of currentCategory.value.questions) {
    if (!answers.value[question.id]) {
      ElMessage.warning(`请完成 "${question.text}" 这道题`)
      return
    }
  }

  const allAnswered = questionnaireData.value.categories.every(category =>
    category.questions.every(question => answers.value[question.id])
  )

  if (!allAnswered) {
    ElMessage.warning('请完成所有问题后再提交')
    return
  }

  analyzing.value = true
  analyzingDialog.value = true

  const answerList = Object.values(answers.value)
  
  const scores = calculateScores(answerList)
  const analysisResult = analyzeConstitution(scores)
  const report = generateReport(analysisResult)
  
  const primaryCode = analysisResult.primaryConstitution.code
  const secondaryCodes = analysisResult.secondaryConstitutions.map(c => c.code)
  const therapies = getRecommendedTherapies(primaryCode, secondaryCodes)

  await simulateAnalysis()

  const resultData = {
    userInfo: { ...userForm.value },
    scores,
    analysisResult,
    report,
    therapies
  }

  localStorage.setItem('lastConstitutionResult', JSON.stringify(resultData))

  analyzingDialog.value = false
  analyzing.value = false

  router.push('/result/local')
}

function goHome() {
  router.push('/')
}

onMounted(() => {
  const savedAnswers = localStorage.getItem('questionnaireAnswers')
  if (savedAnswers) {
    try {
      answers.value = JSON.parse(savedAnswers)
    } catch (e) {
      console.error('恢复答题数据失败', e)
    }
  }
})
</script>
