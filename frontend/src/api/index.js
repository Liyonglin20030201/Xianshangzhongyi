import request from '@/utils/request'

export function login(data) {
  return request({
    url: '/auth/login',
    method: 'post',
    data
  })
}

export function validateToken() {
  return request({
    url: '/auth/validate',
    method: 'post'
  })
}

export function getCategories() {
  return request({
    url: '/questions/categories',
    method: 'get'
  })
}

export function getQuestions() {
  return request({
    url: '/questions',
    method: 'get'
  })
}

export function getQuestionsGrouped() {
  return request({
    url: '/questions/grouped',
    method: 'get'
  })
}

export function submitQuestionnaire(data) {
  return request({
    url: '/questionnaire/submit',
    method: 'post',
    data
  })
}

export function getConstitutions() {
  return request({
    url: '/constitutions',
    method: 'get'
  })
}

export function getConstitutionById(id) {
  return request({
    url: `/constitutions/${id}`,
    method: 'get'
  })
}

export function createConstitution(data) {
  return request({
    url: '/constitutions',
    method: 'post',
    data
  })
}

export function updateConstitution(id, data) {
  return request({
    url: `/constitutions/${id}`,
    method: 'put',
    data
  })
}

export function deleteConstitution(id) {
  return request({
    url: `/constitutions/${id}`,
    method: 'delete'
  })
}

export function getRules() {
  return request({
    url: '/constitutions/rules',
    method: 'get'
  })
}

export function getRulesByConstitution(constitutionId) {
  return request({
    url: `/constitutions/${constitutionId}/rules`,
    method: 'get'
  })
}

export function createRule(data) {
  return request({
    url: '/constitutions/rules',
    method: 'post',
    data
  })
}

export function updateRule(id, data) {
  return request({
    url: `/constitutions/rules/${id}`,
    method: 'put',
    data
  })
}

export function deleteRule(id) {
  return request({
    url: `/constitutions/rules/${id}`,
    method: 'delete'
  })
}

export function getDietTherapies() {
  return request({
    url: '/diet-therapies',
    method: 'get'
  })
}

export function getDietTherapiesByConstitution(constitutionId) {
  return request({
    url: `/diet-therapies/constitution/${constitutionId}`,
    method: 'get'
  })
}

export function createDietTherapy(data) {
  return request({
    url: '/diet-therapies',
    method: 'post',
    data
  })
}

export function updateDietTherapy(id, data) {
  return request({
    url: `/diet-therapies/${id}`,
    method: 'put',
    data
  })
}

export function deleteDietTherapy(id) {
  return request({
    url: `/diet-therapies/${id}`,
    method: 'delete'
  })
}

export function getRecords(params) {
  return request({
    url: '/user-records/paged',
    method: 'get',
    params
  })
}

export function getRecordById(id) {
  return request({
    url: `/user-records/${id}`,
    method: 'get'
  })
}

export function deleteRecord(id) {
  return request({
    url: `/user-records/${id}`,
    method: 'delete'
  })
}

export function getAdmins() {
  return request({
    url: '/admins',
    method: 'get'
  })
}

export function getAdminById(id) {
  return request({
    url: `/admins/${id}`,
    method: 'get'
  })
}

export function createAdmin(data) {
  return request({
    url: '/admins',
    method: 'post',
    data
  })
}

export function updateAdmin(id, data) {
  return request({
    url: `/admins/${id}`,
    method: 'put',
    data
  })
}

export function deleteAdmin(id) {
  return request({
    url: `/admins/${id}`,
    method: 'delete'
  })
}
