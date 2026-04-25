<template>
  <div class="page-container">
    <div class="questionnaire-container">
      <el-card shadow="hover" style="margin-bottom: 20px;">
        <template #header>
          <div style="display: flex; justify-content: space-between; align-items: center;">
            <span style="font-size: 18px; font-weight: 600;">
              <el-icon><Document /></el-icon>
              中医体质辨识问卷
            </span>
            <el-button type="text" @click="goHome">
              <el-icon><Back /></el-icon>
              返回首页
            </el-button>
          </div>
        </template>

        <el-alert type="info" show-icon style="margin-bottom: 20px;">
          <template #title>
            温馨提示
          </template>
          <p>请根据您的实际情况选择最符合您的选项，所有问题完成后将自动分析您的体质类型。</p>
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
            v-for="(category, index) in questionGroups"
            :key="category.category.id"
            :title="category.category.name"
            :description="category.category.description"
          />
        </el-steps>
      </el-card>

      <div v-if="questionGroups.length > 0" class="step-card">
        <h3 style="margin-bottom: 20px; color: #667eea; font-size: 20px;">
          <el-icon><Edit /></el-icon>
          {{ currentGroup.category.name }}
        </h3>

        <div
          v-for="(question, qIndex) in currentGroup.questions"
          :key="question.id"
          class="question-card"
        >
          <div class="question-title">
            <el-tag type="primary" style="margin-right: 10px;">{{ qIndex + 1 }}</el-tag>
            {{ question.questionText }}
            <span v-if="question.questionType === 'MULTI'" style="color: #909399; font-size: 12px;">（可多选）</span>
          </div>

          <div v-if="question.questionType === 'SINGLE'">
            <div
              v-for="option in question.options"
              :key="option.id"
              class="option-item"
              :class="{ selected: isSelected(question.id, option.id) }"
              @click="selectSingle(question.id, option.id, option.optionValue)"
            >
              {{ option.optionText }}
            </div>
          </div>

          <div v-else-if="question.questionType === 'MULTI'">
            <div
              v-for="option in question.options"
              :key="option.id"
              class="option-item"
              :class="{ selected: isMultiSelected(question.id, option.id) }"
              @click="toggleMulti(question.id, option.id, option.optionValue)"
            >
              <el-checkbox :model-value="isMultiSelected(question.id, option.id)" />
              {{ option.optionText }}
            </div>
          </div>
        </div>

        <div style="display: flex; justify-content: space-between; margin-top: 30px;">
          <el-button
            :disabled="currentStep === 0"
            @click="prevStep"
          >
            <el-icon><ArrowLeft /></el-icon>
            上一步
          </el-button>
          <el-button
            v-if="currentStep < questionGroups.length - 1"
            type="primary"
            @click="nextStep"
          >
            下一步
            <el-icon><ArrowRight /></el-icon>
          </el-button>
          <el-button
            v-else
            type="primary"
            :loading="submitting"
            @click="submitQuestionnaire"
          >
            <el-icon><Check /></el-icon>
            提交问卷
          </el-button>
        </div>
      </div>
    </div>

    <el-dialog v-model="loadingVisible" title="正在分析您的体质..." width="400px" :close-on-click-modal="false">
      <div class="loading-mask" style="position: relative; min-height: 150px;">
        <el-icon class="is-loading" :size="48" color="#667eea">
          <Loading />
        </el-icon>
        <p class="loading-text">系统正在根据您的回答进行体质分析...</p>
        <p style="color: #909399; font-size: 14px;">请稍候片刻</p>
      </div>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { 
  Document, 
  Back, 
  Edit,
  ArrowLeft,
  ArrowRight,
  Check,
  Loading
} from '@element-plus/icons-vue'
import { getQuestionsGrouped, submitQuestionnaire } from '@/api'

const router = useRouter()

const questionGroups = ref([])
const currentStep = ref(0)
const submitting = ref(false)
const loadingVisible = ref(false)

const userForm = ref({
  userName: '',
  age: null,
  gender: ''
})

const answers = ref({})

const currentGroup = computed(() => {
  return questionGroups.value[currentStep.value] || { category: {}, questions: [] }
})

onMounted(() => {
  loadQuestions()
})

async function loadQuestions() {
  try {
    const res = await getQuestionsGrouped()
    questionGroups.value = res.data || []
  } catch (error) {
    ElMessage.error('加载问卷失败')
  }
}

function isSelected(questionId, optionId) {
  const answer = answers.value[questionId]
  return answer && answer.optionId === optionId
}

function isMultiSelected(questionId, optionId) {
  const answer = answers.value[questionId]
  return answer && answer.optionIds && answer.optionIds.includes(optionId)
}

function selectSingle(questionId, optionId, score) {
  answers.value[questionId] = {
    questionId,
    optionId,
    score
  }
}

function toggleMulti(questionId, optionId, score) {
  let answer = answers.value[questionId]
  if (!answer) {
    answer = {
      questionId,
      optionIds: [],
      score: 0
    }
    answers.value[questionId] = answer
  }

  const index = answer.optionIds.indexOf(optionId)
  if (index > -1) {
    answer.optionIds.splice(index, 1)
    answer.score -= score
  } else {
    answer.optionIds.push(optionId)
    answer.score += score
  }
}

function prevStep() {
  if (currentStep.value > 0) {
    currentStep.value--
  }
}

function nextStep() {
  const currentQuestions = currentGroup.value.questions || []
  for (const question of currentQuestions) {
    if (!answers.value[question.id]) {
      ElMessage.warning(`请完成第 ${currentQuestions.indexOf(question) + 1} 题`)
      return
    }
  }
  
  if (currentStep.value < questionGroups.value.length - 1) {
    currentStep.value++
  }
}

async function submitQuestionnaire() {
  const currentQuestions = currentGroup.value.questions || []
  for (const question of currentQuestions) {
    if (!answers.value[question.id]) {
      ElMessage.warning(`请完成第 ${currentQuestions.indexOf(question) + 1} 题`)
      return
    }
  }

  const answerList = Object.values(answers.value).map(item => ({
    questionId: item.questionId,
    optionId: item.optionId,
    optionIds: item.optionIds,
    score: item.score
  }))

  submitting.value = true
  loadingVisible.value = true

  try {
    const res = await submitQuestionnaire({
      userName: userForm.value.userName,
      age: userForm.value.age,
      gender: userForm.value.gender,
      answers: answerList
    })

    ElMessage.success('体质分析完成！')
    
    setTimeout(() => {
      loadingVisible.value = false
      router.push(`/result/${res.data.recordId}`)
    }, 1000)
  } catch (error) {
    loadingVisible.value = false
    ElMessage.error('提交失败，请重试')
  } finally {
    submitting.value = false
  }
}

function goHome() {
  router.push('/')
}
</script>
