<template>
  <div class="admin-layout">
    <aside class="admin-sidebar">
      <div style="
        height: 60px;
        display: flex;
        align-items: center;
        justify-content: center;
        border-bottom: 1px solid rgba(255, 255, 255, 0.1);
      ">
        <el-icon :size="24"><Hospital /></el-icon>
        <span style="margin-left: 10px; font-size: 16px; font-weight: 600;">悬丝诊脉</span>
      </div>

      <el-menu
        :default-active="activeMenu"
        background-color="transparent"
        text-color="#bfcbd9"
        active-text-color="#409eff"
        router
        style="border-right: none;"
      >
        <el-menu-item index="/admin/dashboard">
          <el-icon><DataAnalysis /></el-icon>
          <span>仪表盘</span>
        </el-menu-item>

        <el-sub-menu index="questions">
          <template #title>
            <el-icon><Document /></el-icon>
            <span>问卷管理</span>
          </template>
          <el-menu-item index="/admin/questions">问题管理</el-menu-item>
        </el-sub-menu>

        <el-sub-menu index="constitution">
          <template #title>
            <el-icon><User /></el-icon>
            <span>体质管理</span>
          </template>
          <el-menu-item index="/admin/constitutions">体质类型</el-menu-item>
          <el-menu-item index="/admin/rules">判定规则</el-menu-item>
        </el-sub-menu>

        <el-menu-item index="/admin/diet-therapies">
          <el-icon><KnifeFork /></el-icon>
          <span>食疗方管理</span>
        </el-menu-item>

        <el-menu-item index="/admin/records">
          <el-icon><List /></el-icon>
          <span>用户记录</span>
        </el-menu-item>

        <el-menu-item index="/admin/admins">
          <el-icon><Setting /></el-icon>
          <span>管理员管理</span>
        </el-menu-item>
      </el-menu>
    </aside>

    <main class="admin-main">
      <header class="admin-header">
        <div style="display: flex; align-items: center; gap: 15px;">
          <el-breadcrumb separator="/">
            <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
            <el-breadcrumb-item v-if="currentRoute.meta?.title">
              {{ currentRoute.meta.title }}
            </el-breadcrumb-item>
          </el-breadcrumb>
        </div>

        <div style="display: flex; align-items: center; gap: 15px;">
          <el-button type="text" @click="goHome">
            <el-icon><House /></el-icon>
            前台首页
          </el-button>

          <el-dropdown @command="handleCommand">
            <span class="el-dropdown-link" style="display: flex; align-items: center; cursor: pointer;">
              <el-avatar :size="32" style="background: #667eea;">
                {{ adminInfo.realName?.charAt(0) || adminInfo.username?.charAt(0) }}
              </el-avatar>
              <span style="margin-left: 8px; color: #606266;">
                {{ adminInfo.realName || adminInfo.username }}
              </span>
              <el-icon><ArrowDown /></el-icon>
            </span>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item command="profile">个人信息</el-dropdown-item>
                <el-dropdown-item command="logout" divided>退出登录</el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>
      </header>

      <div class="admin-content">
        <router-view />
      </div>
    </main>

    <el-dialog v-model="profileVisible" title="个人信息" width="400px">
      <el-descriptions :column="1" border>
        <el-descriptions-item label="用户名">{{ adminInfo.username }}</el-descriptions-item>
        <el-descriptions-item label="真实姓名">{{ adminInfo.realName || '-' }}</el-descriptions-item>
        <el-descriptions-item label="邮箱">{{ adminInfo.email || '-' }}</el-descriptions-item>
        <el-descriptions-item label="电话">{{ adminInfo.phone || '-' }}</el-descriptions-item>
        <el-descriptions-item label="角色">{{ adminInfo.role === 'SUPER_ADMIN' ? '超级管理员' : '管理员' }}</el-descriptions-item>
      </el-descriptions>
    </el-dialog>
  </div>
</template>

<script setup>
import { computed, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessageBox, ElMessage } from 'element-plus'
import {
  Hospital,
  DataAnalysis,
  Document,
  User,
  KnifeFork,
  List,
  Setting,
  House,
  ArrowDown
} from '@element-plus/icons-vue'
import { useUserStore } from '@/stores/user'

const route = useRoute()
const router = useRouter()
const userStore = useUserStore()

const currentRoute = computed(() => route)
const activeMenu = computed(() => route.path)
const adminInfo = computed(() => userStore.adminInfo)

const profileVisible = ref(false)

function goHome() {
  router.push('/')
}

function handleCommand(command) {
  if (command === 'profile') {
    profileVisible.value = true
  } else if (command === 'logout') {
    ElMessageBox.confirm('确定要退出登录吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    }).then(() => {
      userStore.logout()
      ElMessage.success('已退出登录')
      router.push('/admin/login')
    }).catch(() => {})
  }
}
</script>
