import { createRouter, createWebHistory } from 'vue-router'
import { useUserStore } from '@/stores/user'

const routes = [
  {
    path: '/',
    redirect: '/home'
  },
  {
    path: '/home',
    name: 'Home',
    component: () => import('@/views/Home.vue'),
    meta: { title: '首页' }
  },
  {
    path: '/questionnaire',
    name: 'Questionnaire',
    component: () => import('@/views/Questionnaire.vue'),
    meta: { title: '体质问卷' }
  },
  {
    path: '/result/:recordId',
    name: 'Result',
    component: () => import('@/views/Result.vue'),
    meta: { title: '体质报告' }
  },
  {
    path: '/admin/login',
    name: 'Login',
    component: () => import('@/views/admin/Login.vue'),
    meta: { title: '管理员登录' }
  },
  {
    path: '/admin',
    name: 'AdminLayout',
    component: () => import('@/views/admin/Layout.vue'),
    meta: { title: '后台管理', requiresAuth: true },
    children: [
      {
        path: '',
        redirect: '/admin/dashboard'
      },
      {
        path: 'dashboard',
        name: 'Dashboard',
        component: () => import('@/views/admin/Dashboard.vue'),
        meta: { title: '仪表盘' }
      },
      {
        path: 'questions',
        name: 'QuestionManage',
        component: () => import('@/views/admin/QuestionManage.vue'),
        meta: { title: '问题管理' }
      },
      {
        path: 'constitutions',
        name: 'ConstitutionManage',
        component: () => import('@/views/admin/ConstitutionManage.vue'),
        meta: { title: '体质管理' }
      },
      {
        path: 'diet-therapies',
        name: 'DietTherapyManage',
        component: () => import('@/views/admin/DietTherapyManage.vue'),
        meta: { title: '食疗方管理' }
      },
      {
        path: 'rules',
        name: 'RuleManage',
        component: () => import('@/views/admin/RuleManage.vue'),
        meta: { title: '判定规则管理' }
      },
      {
        path: 'records',
        name: 'RecordManage',
        component: () => import('@/views/admin/RecordManage.vue'),
        meta: { title: '用户记录管理' }
      },
      {
        path: 'admins',
        name: 'AdminManage',
        component: () => import('@/views/admin/AdminManage.vue'),
        meta: { title: '管理员管理' }
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  document.title = to.meta.title ? `${to.meta.title} - 悬丝诊脉` : '悬丝诊脉'

  if (to.meta.requiresAuth) {
    const userStore = useUserStore()
    if (!userStore.token) {
      next({ name: 'Login', query: { redirect: to.fullPath } })
    } else {
      next()
    }
  } else {
    next()
  }
})

export default router
