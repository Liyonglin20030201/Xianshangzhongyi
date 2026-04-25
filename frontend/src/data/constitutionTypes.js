export const CONSTITUTION_TYPES = {
  PING_HE: {
    id: 1,
    code: 'PING_HE',
    name: '平和质',
    color: '#67c23a',
    description: '阴阳气血调和，以体态适中、面色红润、精力充沛等为主要特征',
    characteristics: '体形匀称健壮，面色、肤色润泽，头发稠密有光泽，目光有神，鼻色明润，嗅觉通利，唇色红润，不易疲劳，精力充沛，耐受寒热，睡眠良好，胃纳佳，二便正常，舌色淡红，苔薄白，脉和缓有力',
    tendency: '平素患病较少',
    adaptability: '对自然环境和社会环境适应能力较强',
    suggestion: '饮食有节，劳逸结合，保持充足睡眠，适量运动，心态平和'
  },
  QI_XU: {
    id: 2,
    code: 'QI_XU',
    name: '气虚质',
    color: '#409eff',
    description: '元气不足，以疲乏、气短、自汗等气虚表现为主要特征',
    characteristics: '肌肉松软不实，平素语音低弱，气短懒言，容易疲乏，精神不振，易出汗，舌淡红，舌边有齿痕，脉弱',
    tendency: '易患感冒、内脏下垂等病，病后康复缓慢',
    adaptability: '不耐受风、寒、暑、湿邪',
    suggestion: '宜食益气健脾的食物，如黄芪、党参、山药、大枣等；不宜过度劳累，避免熬夜；可进行轻柔的运动如太极拳、八段锦'
  },
  YANG_XU: {
    id: 3,
    code: 'YANG_XU',
    name: '阳虚质',
    color: '#e6a23c',
    description: '阳气不足，以畏寒怕冷、手足不温等虚寒表现为主要特征',
    characteristics: '肌肉松软不实，平素畏冷，手足不温，喜热饮食，精神不振，舌淡胖嫩，脉沉迟',
    tendency: '易患痰饮、肿胀、泄泻等病，感邪易从寒化',
    adaptability: '耐夏不耐冬，易感风、寒、湿邪',
    suggestion: '宜食温补阳气的食物，如羊肉、狗肉、韭菜、生姜等；注意保暖，避免受凉；适当运动，如日光浴、热水浴'
  },
  YIN_XU: {
    id: 4,
    code: 'YIN_XU',
    name: '阴虚质',
    color: '#f56c6c',
    description: '阴液亏少，以口燥咽干、手足心热等虚热表现为主要特征',
    characteristics: '体形偏瘦，手足心热，口燥咽干，鼻微干，喜冷饮，大便干燥，舌红少津，脉细数',
    tendency: '易患虚劳、失精、不寐等病，感邪易从热化',
    adaptability: '耐冬不耐夏，不耐受暑、热、燥邪',
    suggestion: '宜食滋阴润燥的食物，如银耳、百合、莲子、鸭肉等；避免辛辣刺激食物；保持充足睡眠，避免熬夜；适合静功锻炼'
  },
  TAN_SHI: {
    id: 5,
    code: 'TAN_SHI',
    name: '痰湿质',
    color: '#909399',
    description: '痰湿凝聚，以形体肥胖、腹部肥满、口黏苔腻等痰湿表现为主要特征',
    characteristics: '体形肥胖，腹部肥满松软，面部皮肤油脂较多，多汗且黏，胸闷，痰多，口黏腻或甜，喜食肥甘甜黏，苔腻，脉滑',
    tendency: '易患消渴、中风、胸痹等病',
    adaptability: '对梅雨季节及湿重环境适应能力差',
    suggestion: '宜食健脾祛湿、化痰散结的食物，如薏米、冬瓜、陈皮、白萝卜等；控制饮食，少食肥甘厚味；加强运动，促进气血运行'
  },
  SHI_RE: {
    id: 6,
    code: 'SHI_RE',
    name: '湿热质',
    color: '#b37d15',
    description: '湿热内蕴，以面垢油光、口苦、苔黄腻等湿热表现为主要特征',
    characteristics: '形体中等或偏瘦，面垢油光，易生痤疮，口苦口干，身重困倦，大便黏滞不畅或燥结，小便短黄，男性易阴囊潮湿，女性易带下增多，舌质偏红，苔黄腻，脉滑数',
    tendency: '易患疮疖、黄疸、热淋等病',
    adaptability: '对夏末秋初湿热气候，湿重或气温偏高环境较难适应',
    suggestion: '宜食清热利湿的食物，如绿豆、苦瓜、冬瓜、薏苡仁等；避免辛辣燥热食物；保持居住环境干燥通风；适当运动，增强体质'
  },
  XUE_YU: {
    id: 7,
    code: 'XUE_YU',
    name: '血瘀质',
    color: '#606266',
    description: '血行不畅，以肤色晦黯、舌质紫黯等血瘀表现为主要特征',
    characteristics: '胖瘦均见，肤色晦黯，色素沉着，容易出现瘀斑，口唇黯淡，舌黯或有瘀点，舌下络脉紫黯或增粗，脉涩',
    tendency: '易患癥瘕及痛证、血证等',
    adaptability: '不耐受寒邪',
    suggestion: '宜食活血化瘀的食物，如桃仁、红花、山楂、黑木耳等；保持心情舒畅，避免忧郁；适当运动，促进血液循环；可进行艾灸、推拿等理疗'
  },
  QI_YU: {
    id: 8,
    code: 'QI_YU',
    name: '气郁质',
    color: '#c2c2c2',
    description: '气机郁滞，以神情抑郁、忧虑脆弱等气郁表现为主要特征',
    characteristics: '形体瘦者为多，神情抑郁，情感脆弱，烦闷不乐，舌淡红，苔薄白，脉弦',
    tendency: '易患脏躁、梅核气、百合病及郁证等',
    adaptability: '对精神刺激适应能力较差，不适应阴雨天气',
    suggestion: '宜食疏肝理气的食物，如玫瑰花、茉莉花、陈皮、佛手等；保持心情开朗，多参加社交活动；适当运动，如散步、瑜伽等'
  },
  TE_BING: {
    id: 9,
    code: 'TE_BING',
    name: '特禀质',
    color: '#8b4513',
    description: '先天失常，以生理缺陷、过敏反应等为主要特征',
    characteristics: '过敏体质者一般无特殊，先天禀赋异常者或有畸形，或有生理缺陷，过敏体质者常见哮喘、风团、咽痒、鼻塞、喷嚏等，患遗传性疾病者有垂直遗传、先天性、家族性特征',
    tendency: '过敏体质者易患哮喘、荨麻疹、花粉症及药物过敏等',
    adaptability: '适应能力差，如过敏体质者对易致过敏季节适应能力差，易引发宿疾',
    suggestion: '宜食益气固表的食物，如黄芪、防风、灵芝、红枣等；避免接触过敏原；注意饮食卫生，忌食辛辣、腥膻发物；增强体质，提高免疫力'
  }
}

export const CONSTITUTION_LIST = Object.values(CONSTITUTION_TYPES)

export function getConstitutionByCode(code) {
  return CONSTITUTION_TYPES[code] || null
}

export function getConstitutionById(id) {
  return CONSTITUTION_LIST.find(c => c.id === id) || null
}
