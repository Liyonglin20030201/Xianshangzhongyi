import { CONSTITUTION_TYPES, CONSTITUTION_LIST } from '@/data/constitutionTypes'

const PING_HE_THRESHOLD = 15
const SECONDARY_THRESHOLD = 12
const MIN_SCORE_FOR_JUDGMENT = 20

export function calculateScores(answers) {
  const scores = {}
  
  for (const code of Object.keys(CONSTITUTION_TYPES)) {
    scores[code] = 0
  }

  for (const answer of answers) {
    if (answer.scores) {
      for (const [code, score] of Object.entries(answer.scores)) {
        if (scores[code] !== undefined) {
          scores[code] += score
        }
      }
    }
  }

  return scores
}

export function analyzeConstitution(scores) {
  const sortedScores = Object.entries(scores)
    .map(([code, score]) => ({ code, score }))
    .sort((a, b) => b.score - a.score)

  const totalScore = Object.values(scores).reduce((sum, score) => sum + score, 0)

  if (totalScore < PING_HE_THRESHOLD) {
    return {
      primaryConstitution: CONSTITUTION_TYPES.PING_HE,
      secondaryConstitutions: [],
      scores,
      totalScore,
      isPingHe: true
    }
  }

  const topScore = sortedScores[0]
  
  let primaryConstitution = CONSTITUTION_TYPES[topScore.code]
  let isPingHe = false

  if (topScore.code === 'PING_HE' && topScore.score < MIN_SCORE_FOR_JUDGMENT) {
    const nextTop = sortedScores.find(s => s.code !== 'PING_HE')
    if (nextTop && nextTop.score >= MIN_SCORE_FOR_JUDGMENT) {
      primaryConstitution = CONSTITUTION_TYPES[nextTop.code]
    } else {
      primaryConstitution = CONSTITUTION_TYPES.PING_HE
      isPingHe = true
    }
  }

  const secondaries = sortedScores
    .filter(s => s.code !== primaryConstitution.code && s.score >= SECONDARY_THRESHOLD)
    .slice(0, 3)
    .map(s => ({
      ...CONSTITUTION_TYPES[s.code],
      score: s.score
    }))

  return {
    primaryConstitution,
    secondaryConstitutions: secondaries,
    scores,
    totalScore,
    isPingHe
  }
}

export function getConstitutionLevel(score) {
  if (score < 10) return { level: '无', color: '#909399', description: '该体质倾向不明显' }
  if (score < 20) return { level: '轻度', color: '#e6a23c', description: '有轻度该体质倾向' }
  if (score < 35) return { level: '中度', color: '#f56c6c', description: '有中度该体质倾向' }
  return { level: '重度', color: '#ff4d4f', description: '有明显该体质倾向' }
}

export function generateReport(analysisResult) {
  const { primaryConstitution, secondaryConstitutions, scores, totalScore } = analysisResult

  let report = `【体质判定报告】\n\n`
  report += `判定日期：${new Date().toLocaleDateString('zh-CN')}\n\n`
  report += `主要体质：${primaryConstitution.name}\n`
  report += `体质评分：${scores[primaryConstitution.code]}分\n\n`
  
  if (secondaryConstitutions.length > 0) {
    report += `兼夹体质：\n`
    secondaryConstitutions.forEach(c => {
      report += `  - ${c.name} (${c.score}分)\n`
    })
    report += '\n'
  }

  report += `【${primaryConstitution.name}特征】\n`
  report += `${primaryConstitution.characteristics}\n\n`
  
  report += `【发病倾向】\n`
  report += `${primaryConstitution.tendency}\n\n`
  
  report += `【适应能力】\n`
  report += `${primaryConstitution.adaptability}\n\n`
  
  report += `【养生建议】\n`
  report += `${primaryConstitution.suggestion}\n\n`

  if (secondaryConstitutions.length > 0) {
    report += `【兼夹体质说明】\n`
    secondaryConstitutions.forEach(c => {
      report += `\n【${c.name}】\n`
      report += `${c.description}\n`
      const level = getConstitutionLevel(c.score)
      report += `倾向程度：${level.level} (${level.description})\n`
    })
  }

  return report
}

export function getConstitutionComparison(scores) {
  return Object.entries(scores)
    .map(([code, score]) => ({
      code,
      name: CONSTITUTION_TYPES[code]?.name || code,
      score,
      color: CONSTITUTION_TYPES[code]?.color || '#909399',
      level: getConstitutionLevel(score)
    }))
    .sort((a, b) => b.score - a.score)
}

export function getMainConstitutionInfo(analysisResult) {
  const { primaryConstitution, secondaryConstitutions, scores } = analysisResult
  const primaryLevel = getConstitutionLevel(scores[primaryConstitution.code])

  return {
    name: primaryConstitution.name,
    code: primaryConstitution.code,
    color: primaryConstitution.color,
    score: scores[primaryConstitution.code],
    level: primaryLevel.level,
    levelDescription: primaryLevel.description,
    description: primaryConstitution.description,
    characteristics: primaryConstitution.characteristics,
    tendency: primaryConstitution.tendency,
    adaptability: primaryConstitution.adaptability,
    suggestion: primaryConstitution.suggestion,
    secondaries: secondaryConstitutions.map(c => ({
      name: c.name,
      code: c.code,
      color: c.color,
      score: c.score,
      description: c.description,
      level: getConstitutionLevel(c.score)
    }))
  }
}
