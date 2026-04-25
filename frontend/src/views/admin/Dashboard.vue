<template>
  <div>
    <el-row :gutter="20" style="margin-bottom: 20px;">
      <el-col :span="6">
        <el-card shadow="hover">
          <div style="display: flex; align-items: center; justify-content: space-between;">
            <div>
              <p style="color: #909399; font-size: 14px; margin-bottom: 5px;">问卷总数</p>
              <p style="font-size: 28px; font-weight: 600; color: #409eff;">{{ stats.questionCount }}</p>
            </div>
            <div style="
              width: 60px;
              height: 60px;
              background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
              border-radius: 12px;
              display: flex;
              align-items: center;
              justify-content: center;
            ">
              <el-icon :size="30" color="#fff"><Document /></el-icon>
            </div>
          </div>
        </el-card>
      </el-col>

      <el-col :span="6">
        <el-card shadow="hover">
          <div style="display: flex; align-items: center; justify-content: space-between;">
            <div>
              <p style="color: #909399; font-size: 14px; margin-bottom: 5px;">体质类型</p>
              <p style="font-size: 28px; font-weight: 600; color: #67c23a;">{{ stats.constitutionCount }}</p>
            </div>
            <div style="
              width: 60px;
              height: 60px;
              background: linear-gradient(135deg, #11998e 0%, #38ef7d 100%);
              border-radius: 12px;
              display: flex;
              align-items: center;
              justify-content: center;
            ">
              <el-icon :size="30" color="#fff"><User /></el-icon>
            </div>
          </div>
        </el-card>
      </el-col>

      <el-col :span="6">
        <el-card shadow="hover">
          <div style="display: flex; align-items: center; justify-content: space-between;">
            <div>
              <p style="color: #909399; font-size: 14px; margin-bottom: 5px;">食疗方</p>
              <p style="font-size: 28px; font-weight: 600; color: #e6a23c;">{{ stats.dietTherapyCount }}</p>
            </div>
            <div style="
              width: 60px;
              height: 60px;
              background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
              border-radius: 12px;
              display: flex;
              align-items: center;
              justify-content: center;
            ">
              <el-icon :size="30" color="#fff"><KnifeFork /></el-icon>
            </div>
          </div>
        </el-card>
      </el-col>

      <el-col :span="6">
        <el-card shadow="hover">
          <div style="display: flex; align-items: center; justify-content: space-between;">
            <div>
              <p style="color: #909399; font-size: 14px; margin-bottom: 5px;">用户记录</p>
              <p style="font-size: 28px; font-weight: 600; color: #f56c6c;">{{ stats.recordCount }}</p>
            </div>
            <div style="
              width: 60px;
              height: 60px;
              background: linear-gradient(135deg, #fa709a 0%, #fee140 100%);
              border-radius: 12px;
              display: flex;
              align-items: center;
              justify-content: center;
            ">
              <el-icon :size="30" color="#fff"><List /></el-icon>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20">
      <el-col :span="16">
        <el-card shadow="hover">
          <template #header>
            <span style="font-weight: 600;">系统说明</span>
          </template>

          <el-alert
            title="悬丝诊脉 - 线上中医体质辨识与食疗推荐系统"
            type="info"
            show-icon
            :closable="false"
            style="margin-bottom: 20px;"
          >
            <template #default>
              <p>本系统基于中医九种体质理论，通过数字化的望闻问切问卷，智能分析用户的体质类型，并推荐个性化的食疗养生方案。</p>
            </template>
          </el-alert>

          <el-descriptions title="九种体质类型" :column="3" border>
            <el-descriptions-item label="平和质">阴阳气血调和，体态适中</el-descriptions-item>
            <el-descriptions-item label="气虚质">元气不足，疲乏气短</el-descriptions-item>
            <el-descriptions-item label="阳虚质">阳气不足，畏寒怕冷</el-descriptions-item>
            <el-descriptions-item label="阴虚质">阴液亏少，口燥咽干</el-descriptions-item>
            <el-descriptions-item label="痰湿质">痰湿凝聚，形体肥胖</el-descriptions-item>
            <el-descriptions-item label="湿热质">湿热内蕴，面垢油光</el-descriptions-item>
            <el-descriptions-item label="血瘀质">血行不畅，肤色晦黯</el-descriptions-item>
            <el-descriptions-item label="气郁质">气机郁滞，神情抑郁</el-descriptions-item>
            <el-descriptions-item label="特禀质">先天失常，过敏反应</el-descriptions-item>
          </el-descriptions>
        </el-card>
      </el-col>

      <el-col :span="8">
        <el-card shadow="hover">
          <template #header>
            <span style="font-weight: 600;">快捷操作</span>
          </template>

          <div style="display: flex; flex-direction: column; gap: 10px;">
            <el-button type="primary" style="justify-content: flex-start;" @click="goTo('/admin/questions')">
              <el-icon><Edit /></el-icon>
              管理问卷问题
            </el-button>
            <el-button type="success" style="justify-content: flex-start;" @click="goTo('/admin/constitutions')">
              <el-icon><User /></el-icon>
              管理体质类型
            </el-button>
            <el-button type="warning" style="justify-content: flex-start;" @click="goTo('/admin/diet-therapies')">
              <el-icon><KnifeFork /></el-icon>
              管理食疗方
            </el-button>
            <el-button type="danger" style="justify-content: flex-start;" @click="goTo('/admin/rules')">
              <el-icon><Setting /></el-icon>
              管理判定规则
            </el-button>
            <el-button type="info" style="justify-content: flex-start;" @click="goTo('/admin/records')">
              <el-icon><List /></el-icon>
              查看用户记录
            </el-button>
          </div>
        </el-card>

        <el-card shadow="hover" style="margin-top: 20px;">
          <template #header>
            <span style="font-weight: 600;">统计信息</span>
          </template>

          <el-progress :percentage="75" :format="() => '问卷完成率 75%'" />
          <el-progress :percentage="85" status="success" :format="() => '体质判定准确率 85%'" style="margin: 15px 0;" />
          <el-progress :percentage="60" status="warning" :format="() => '食疗方覆盖率 60%'" />
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import {
  Document,
  User,
  KnifeFork,
  List,
  Edit,
  Setting
} from '@element-plus/icons-vue'
import { getQuestions, getConstitutions, getDietTherapies, getRecords } from '@/api'

const router = useRouter()

const stats = ref({
  questionCount: 0,
  constitutionCount: 0,
  dietTherapyCount: 0,
  recordCount: 0
})

onMounted(() => {
  loadStats()
})

async function loadStats() {
  try {
    const [questionsRes, constitutionsRes, therapiesRes, recordsRes] = await Promise.all([
      getQuestions().catch(() => ({ data: [] })),
      getConstitutions().catch(() => ({ data: [] })),
      getDietTherapies().catch(() => ({ data: [] })),
      getRecords({ page: 0, size: 1 }).catch(() => ({ data: { totalElements: 0 } }))
    ])

    stats.value.questionCount = questionsRes.data?.length || 0
    stats.value.constitutionCount = constitutionsRes.data?.length || 0
    stats.value.dietTherapyCount = therapiesRes.data?.length || 0
    stats.value.recordCount = recordsRes.data?.totalElements || 0
  } catch (error) {
    console.error('加载统计数据失败', error)
  }
}

function goTo(path) {
  router.push(path)
}
</script>
