<template>
  <div class="home-container">
    <header class="home-header">
      <div class="logo">
        <el-icon :size="32" color="#667eea"><Hospital /></el-icon>
        <span>悬丝诊脉</span>
      </div>
      <div class="header-actions">
        <el-button type="primary" @click="goToAdmin">
          <el-icon><User /></el-icon>
          管理员登录
        </el-button>
      </div>
    </header>

    <main class="home-content">
      <div style="text-align: center; margin-bottom: 40px;">
        <h1 class="home-title">中医体质辨识与食疗推荐</h1>
        <p class="home-subtitle">
          基于中医九种体质理论，通过数字化的望闻问切问卷，<br />
          智能分析您的体质类型，并为您推荐个性化的食疗养生方案。
        </p>
      </div>

      <div class="feature-list">
        <div class="feature-item">
          <div class="feature-icon">
            <el-icon :size="48"><Document /></el-icon>
          </div>
          <h3 class="feature-title">智能问卷</h3>
          <p class="feature-desc">
            基于传统中医望闻问切四诊合参，<br />
            数字化问卷引导您完成体质测评
          </p>
        </div>

        <div class="feature-item">
          <div class="feature-icon">
            <el-icon :size="48"><DataAnalysis /></el-icon>
          </div>
          <h3 class="feature-title">精准判定</h3>
          <p class="feature-desc">
            采用科学的体质判定算法，<br />
            支持单一体质和兼夹体质的精准识别
          </p>
        </div>

        <div class="feature-item">
          <div class="feature-icon">
            <el-icon :size="48"><Cpu /></el-icon>
          </div>
          <h3 class="feature-title">食疗推荐</h3>
          <p class="feature-desc">
            根据体质类型推荐专属食疗方案，<br />
            包含食材清单、做法步骤及功效说明
          </p>
        </div>
      </div>

      <div class="constitution-list">
        <span class="constitution-tag">平和质</span>
        <span class="constitution-tag">气虚质</span>
        <span class="constitution-tag">阳虚质</span>
        <span class="constitution-tag">阴虚质</span>
        <span class="constitution-tag">痰湿质</span>
        <span class="constitution-tag">湿热质</span>
        <span class="constitution-tag">血瘀质</span>
        <span class="constitution-tag">气郁质</span>
        <span class="constitution-tag">特禀质</span>
      </div>

      <div class="start-btn" style="margin-top: 50px;">
        <el-button type="primary" size="large" @click="startQuestionnaire">
          <el-icon><Right /></el-icon>
          开始体质测评
        </el-button>
      </div>
    </main>
  </div>
</template>

<script setup>
import { useRouter } from 'vue-router'
import { 
  Hospital, 
  User, 
  Document, 
  DataAnalysis, 
  Cpu,
  Right
} from '@element-plus/icons-vue'

const router = useRouter()

function startQuestionnaire() {
  router.push('/questionnaire')
}

function goToAdmin() {
  router.push('/admin/login')
}
</script>
