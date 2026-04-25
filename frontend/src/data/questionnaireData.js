import { CONSTITUTION_TYPES } from './constitutionTypes'

export const QUESTIONNAIRE_DATA = {
  categories: [
    {
      id: 'WANG',
      code: 'WANG',
      name: '望诊',
      description: '观察舌象、面色、形体等',
      icon: 'View',
      questions: [
        {
          id: 'W001',
          text: '您的舌象是怎样的？（请对照镜子观察）',
          type: 'single',
          options: [
            {
              id: 'W001_A',
              text: '舌色淡红，舌苔薄白，舌质润泽',
              scores: { PING_HE: 0 }
            },
            {
              id: 'W001_B',
              text: '舌质淡白，舌体胖大，舌边有齿痕',
              scores: { QI_XU: 5, YANG_XU: 4, TAN_SHI: 3 }
            },
            {
              id: 'W001_C',
              text: '舌质红，舌苔少或无苔，舌面干燥',
              scores: { YIN_XU: 5 }
            },
            {
              id: 'W001_D',
              text: '舌质紫暗或有瘀斑、瘀点',
              scores: { XUE_YU: 6 }
            },
            {
              id: 'W001_E',
              text: '舌苔厚腻，或白腻或黄腻',
              scores: { TAN_SHI: 5, SHI_RE: 4 }
            },
            {
              id: 'W001_F',
              text: '舌质红，舌苔黄腻',
              scores: { SHI_RE: 6, YIN_XU: 2 }
            }
          ]
        },
        {
          id: 'W002',
          text: '您的面色通常是怎样的？',
          type: 'single',
          options: [
            {
              id: 'W002_A',
              text: '面色红润有光泽，肤色均匀',
              scores: { PING_HE: 0 }
            },
            {
              id: 'W002_B',
              text: '面色苍白或萎黄，没有光泽',
              scores: { QI_XU: 5, YANG_XU: 4 }
            },
            {
              id: 'W002_C',
              text: '面色潮红，尤其是两颧部位',
              scores: { YIN_XU: 5 }
            },
            {
              id: 'W002_D',
              text: '面色晦暗，或有色素沉着、黄褐斑',
              scores: { XUE_YU: 5, YANG_XU: 2 }
            },
            {
              id: 'W002_E',
              text: '面部皮肤油腻，容易出油',
              scores: { TAN_SHI: 4, SHI_RE: 5 }
            },
            {
              id: 'W002_F',
              text: '面色发黄或发黄暗',
              scores: { TAN_SHI: 4, QI_XU: 3 }
            }
          ]
        },
        {
          id: 'W003',
          text: '您的体型是怎样的？',
          type: 'single',
          options: [
            {
              id: 'W003_A',
              text: '体型匀称健壮，不胖不瘦',
              scores: { PING_HE: 0 }
            },
            {
              id: 'W003_B',
              text: '体型偏瘦，肌肉不结实',
              scores: { YIN_XU: 4, QI_YU: 3 }
            },
            {
              id: 'W003_C',
              text: '体型肥胖，尤其是腹部松软',
              scores: { TAN_SHI: 6, YANG_XU: 3 }
            },
            {
              id: 'W003_D',
              text: '肌肉松软不实，容易疲劳',
              scores: { QI_XU: 5, YANG_XU: 3 }
            },
            {
              id: 'W003_E',
              text: '体型中等，但皮肤油腻，容易生痘',
              scores: { SHI_RE: 5, TAN_SHI: 3 }
            }
          ]
        },
        {
          id: 'W004',
          text: '您的头发状态是怎样的？',
          type: 'single',
          options: [
            {
              id: 'W004_A',
              text: '头发浓密有光泽，不易脱落',
              scores: { PING_HE: 0 }
            },
            {
              id: 'W004_B',
              text: '头发细软，容易脱落，发色偏黄',
              scores: { QI_XU: 4, YANG_XU: 3 }
            },
            {
              id: 'W004_C',
              text: '头发干枯，分叉多，容易断',
              scores: { YIN_XU: 5, XUE_YU: 2 }
            },
            {
              id: 'W004_D',
              text: '头发油腻，头皮屑多',
              scores: { TAN_SHI: 4, SHI_RE: 5 }
            },
            {
              id: 'W004_E',
              text: '头发早白，或有较多白发',
              scores: { YANG_XU: 4, YIN_XU: 3, XUE_YU: 2 }
            }
          ]
        },
        {
          id: 'W005',
          text: '您的眼睛状态是怎样的？',
          type: 'single',
          options: [
            {
              id: 'W005_A',
              text: '目光有神，视物清晰',
              scores: { PING_HE: 0 }
            },
            {
              id: 'W005_B',
              text: '眼睛容易疲劳，视物模糊',
              scores: { QI_XU: 4, YIN_XU: 3 }
            },
            {
              id: 'W005_C',
              text: '眼睛干涩，口干，眼分泌物少',
              scores: { YIN_XU: 5, QI_YU: 2 }
            },
            {
              id: 'W005_D',
              text: '眼睛红血丝多，眼部分泌物多',
              scores: { SHI_RE: 5, YIN_XU: 3 }
            },
            {
              id: 'W005_E',
              text: '眼睛浮肿，尤其是早晨',
              scores: { YANG_XU: 5, TAN_SHI: 4 }
            },
            {
              id: 'W005_F',
              text: '目光无神，精神不振',
              scores: { QI_XU: 5, YANG_XU: 4, QI_YU: 3 }
            }
          ]
        }
      ]
    },
    {
      id: 'WEN',
      code: 'WEN',
      name: '闻诊',
      description: '听声音、嗅气味',
      icon: 'Microphone',
      questions: [
        {
          id: 'WEN001',
          text: '您说话的声音是怎样的？',
          type: 'single',
          options: [
            {
              id: 'WEN001_A',
              text: '声音洪亮有力，说话流畅',
              scores: { PING_HE: 0 }
            },
            {
              id: 'WEN001_B',
              text: '声音低微，说话无力，懒言少语',
              scores: { QI_XU: 6, YANG_XU: 3 }
            },
            {
              id: 'WEN001_C',
              text: '声音高亢，说话急促，容易激动',
              scores: { YIN_XU: 4, SHI_RE: 3, QI_YU: 3 }
            },
            {
              id: 'WEN001_D',
              text: '说话时喜欢叹气，胸闷不舒',
              scores: { QI_YU: 5, QI_XU: 2 }
            },
            {
              id: 'WEN001_E',
              text: '声音重浊，痰多，说话有痰音',
              scores: { TAN_SHI: 5, SHI_RE: 2 }
            }
          ]
        },
        {
          id: 'WEN002',
          text: '您平时呼吸状态是怎样的？',
          type: 'single',
          options: [
            {
              id: 'WEN002_A',
              text: '呼吸平稳，深浅适中',
              scores: { PING_HE: 0 }
            },
            {
              id: 'WEN002_B',
              text: '呼吸微弱，气短，稍微活动就气喘',
              scores: { QI_XU: 6, YANG_XU: 4 }
            },
            {
              id: 'WEN002_C',
              text: '呼吸气粗，容易喘气，胸闷',
              scores: { SHI_RE: 4, TAN_SHI: 4, QI_YU: 3 }
            },
            {
              id: 'WEN002_D',
              text: '喜欢深呼吸，叹气后舒服',
              scores: { QI_YU: 5, QI_XU: 2 }
            },
            {
              id: 'WEN002_E',
              text: '夜间打鼾严重，张口呼吸',
              scores: { TAN_SHI: 5, YANG_XU: 3 }
            }
          ]
        },
        {
          id: 'WEN003',
          text: '您是否有口气问题？',
          type: 'single',
          options: [
            {
              id: 'WEN003_A',
              text: '没有明显口气',
              scores: { PING_HE: 0 }
            },
            {
              id: 'WEN003_B',
              text: '经常有口臭，口苦',
              scores: { SHI_RE: 6, YIN_XU: 3 }
            },
            {
              id: 'WEN003_C',
              text: '口淡无味，食欲不振',
              scores: { QI_XU: 4, YANG_XU: 4, TAN_SHI: 3 }
            },
            {
              id: 'WEN003_D',
              text: '口中黏腻，有甜味感',
              scores: { TAN_SHI: 5, SHI_RE: 4 }
            },
            {
              id: 'WEN003_E',
              text: '偶尔有口气，不严重',
              scores: { SHI_RE: 2 }
            }
          ]
        },
        {
          id: 'WEN004',
          text: '您是否经常咳嗽或有痰？',
          type: 'single',
          options: [
            {
              id: 'WEN004_A',
              text: '很少咳嗽，无痰',
              scores: { PING_HE: 0 }
            },
            {
              id: 'WEN004_B',
              text: '经常咳嗽，痰多色白',
              scores: { TAN_SHI: 5, YANG_XU: 3 }
            },
            {
              id: 'WEN004_C',
              text: '咳嗽，痰黄稠，不易咳出',
              scores: { SHI_RE: 5, YIN_XU: 2 }
            },
            {
              id: 'WEN004_D',
              text: '干咳无痰或少痰，咽干',
              scores: { YIN_XU: 5, QI_YU: 2 }
            },
            {
              id: 'WEN004_E',
              text: '咳嗽无力，声音低微',
              scores: { QI_XU: 5, YANG_XU: 4 }
            }
          ]
        }
      ]
    },
    {
      id: 'WEN_ZHEN',
      code: 'WEN_ZHEN',
      name: '问诊',
      description: '询问症状、生活习惯',
      icon: 'ChatDotSquare',
      questions: [
        {
          id: 'WZ001',
          text: '您平时的精力状态如何？',
          type: 'single',
          options: [
            {
              id: 'WZ001_A',
              text: '精力充沛，一天到晚都有精神',
              scores: { PING_HE: 0 }
            },
            {
              id: 'WZ001_B',
              text: '容易疲劳，下午尤其明显',
              scores: { QI_XU: 5, TAN_SHI: 3 }
            },
            {
              id: 'WZ001_C',
              text: '精神不振，总是想睡觉',
              scores: { YANG_XU: 5, QI_XU: 4, TAN_SHI: 3 }
            },
            {
              id: 'WZ001_D',
              text: '烦躁不安，容易激动',
              scores: { YIN_XU: 4, SHI_RE: 3, QI_YU: 3 }
            },
            {
              id: 'WZ001_E',
              text: '情绪低落，忧郁，对事情提不起兴趣',
              scores: { QI_YU: 6, QI_XU: 3 }
            }
          ]
        },
        {
          id: 'WZ002',
          text: '您对寒热的感觉是怎样的？',
          type: 'single',
          options: [
            {
              id: 'WZ002_A',
              text: '寒热适中，冬天不怕冷，夏天不怕热',
              scores: { PING_HE: 0 }
            },
            {
              id: 'WZ002_B',
              text: '平时怕冷，手脚冰凉，冬天特别怕冷',
              scores: { YANG_XU: 7, QI_XU: 3 }
            },
            {
              id: 'WZ002_C',
              text: '平时怕热，手脚心发热，喜欢喝冷饮',
              scores: { YIN_XU: 6, SHI_RE: 4 }
            },
            {
              id: 'WZ002_D',
              text: '有时怕冷有时怕热，寒热往来',
              scores: { QI_YU: 4, QI_XU: 2 }
            },
            {
              id: 'WZ002_E',
              text: '身体沉重，怕热又怕冷，头重如裹',
              scores: { TAN_SHI: 5, SHI_RE: 4 }
            }
          ]
        },
        {
          id: 'WZ003',
          text: '您的出汗情况是怎样的？',
          type: 'single',
          options: [
            {
              id: 'WZ003_A',
              text: '出汗正常，活动后才出汗',
              scores: { PING_HE: 0 }
            },
            {
              id: 'WZ003_B',
              text: '稍微活动就出汗，平时也容易出汗',
              scores: { QI_XU: 6, YANG_XU: 3 }
            },
            {
              id: 'WZ003_C',
              text: '夜间睡觉时出汗（盗汗），醒后汗止',
              scores: { YIN_XU: 6 }
            },
            {
              id: 'WZ003_D',
              text: '出汗较多，且感觉黏腻',
              scores: { TAN_SHI: 5, SHI_RE: 5 }
            },
            {
              id: 'WZ003_E',
              text: '很少出汗，即使夏天也不出汗',
              scores: { YANG_XU: 3, XUE_YU: 3, QI_YU: 2 }
            }
          ]
        },
        {
          id: 'WZ004',
          text: '您的睡眠质量如何？',
          type: 'single',
          options: [
            {
              id: 'WZ004_A',
              text: '睡眠良好，入睡快，醒后精神好',
              scores: { PING_HE: 0 }
            },
            {
              id: 'WZ004_B',
              text: '容易入睡，但睡眠较浅，容易醒',
              scores: { QI_XU: 4, QI_YU: 2 }
            },
            {
              id: 'WZ004_C',
              text: '入睡困难，多梦易醒，甚至失眠',
              scores: { YIN_XU: 5, QI_YU: 4, XUE_YU: 3 }
            },
            {
              id: 'WZ004_D',
              text: '睡眠尚可，但醒后仍感疲倦',
              scores: { QI_XU: 4, TAN_SHI: 4, YANG_XU: 3 }
            },
            {
              id: 'WZ004_E',
              text: '嗜睡，总是想睡觉，睡眠很多',
              scores: { YANG_XU: 5, TAN_SHI: 5, QI_XU: 3 }
            },
            {
              id: 'WZ004_F',
              text: '睡眠时多梦，噩梦多',
              scores: { QI_YU: 4, YIN_XU: 3, XUE_YU: 2 }
            }
          ]
        },
        {
          id: 'WZ005',
          text: '您的食欲和饮食习惯是怎样的？',
          type: 'single',
          options: [
            {
              id: 'WZ005_A',
              text: '食欲良好，饮食规律',
              scores: { PING_HE: 0 }
            },
            {
              id: 'WZ005_B',
              text: '食欲不振，容易腹胀，吃完饭后更甚',
              scores: { QI_XU: 5, TAN_SHI: 4, YANG_XU: 3 }
            },
            {
              id: 'WZ005_C',
              text: '食欲旺盛，容易饥饿，喜欢吃冷食',
              scores: { YIN_XU: 4, SHI_RE: 5 }
            },
            {
              id: 'WZ005_D',
              text: '喜欢吃甜食、油腻食物，口味重',
              scores: { TAN_SHI: 6, SHI_RE: 3 }
            },
            {
              id: 'WZ005_E',
              text: '喜欢吃辛辣、热性食物，无辣不欢',
              scores: { SHI_RE: 4, YIN_XU: 3, YANG_XU: 2 }
            },
            {
              id: 'WZ005_F',
              text: '食欲不振，但喜欢吃凉的',
              scores: { SHI_RE: 4, YIN_XU: 3 }
            }
          ]
        },
        {
          id: 'WZ006',
          text: '您的大便情况是怎样的？',
          type: 'single',
          options: [
            {
              id: 'WZ006_A',
              text: '大便正常，每天1-2次，成形',
              scores: { PING_HE: 0 }
            },
            {
              id: 'WZ006_B',
              text: '大便稀溏，容易腹泻，吃凉的更严重',
              scores: { YANG_XU: 6, QI_XU: 5 }
            },
            {
              id: 'WZ006_C',
              text: '大便干燥，便秘，排便困难',
              scores: { YIN_XU: 5, SHI_RE: 4, QI_YU: 3 }
            },
            {
              id: 'WZ006_D',
              text: '大便黏滞不爽，排便不干净',
              scores: { TAN_SHI: 5, SHI_RE: 5 }
            },
            {
              id: 'WZ006_E',
              text: '便秘与腹泻交替出现',
              scores: { QI_YU: 4, QI_XU: 3, TAN_SHI: 2 }
            },
            {
              id: 'WZ006_F',
              text: '大便先硬后溏',
              scores: { QI_XU: 4, YIN_XU: 3, TAN_SHI: 2 }
            }
          ]
        },
        {
          id: 'WZ007',
          text: '您的小便情况是怎样的？',
          type: 'single',
          options: [
            {
              id: 'WZ007_A',
              text: '小便正常，颜色清或淡黄',
              scores: { PING_HE: 0 }
            },
            {
              id: 'WZ007_B',
              text: '小便频繁，颜色清长，夜尿多',
              scores: { YANG_XU: 6, QI_XU: 4 }
            },
            {
              id: 'WZ007_C',
              text: '小便短少，颜色深黄，有灼热感',
              scores: { SHI_RE: 5, YIN_XU: 4 }
            },
            {
              id: 'WZ007_D',
              text: '小便浑浊，或有泡沫多',
              scores: { TAN_SHI: 5, SHI_RE: 3, QI_XU: 3 }
            },
            {
              id: 'WZ007_E',
              text: '小便不畅，淋漓不尽',
              scores: { QI_XU: 4, YANG_XU: 3, QI_YU: 2 }
            }
          ]
        },
        {
          id: 'WZ008',
          text: '您的情绪状态是怎样的？',
          type: 'single',
          options: [
            {
              id: 'WZ008_A',
              text: '情绪稳定，心情舒畅',
              scores: { PING_HE: 0 }
            },
            {
              id: 'WZ008_B',
              text: '容易忧郁、焦虑，喜欢叹气',
              scores: { QI_YU: 6, QI_XU: 2 }
            },
            {
              id: 'WZ008_C',
              text: '容易急躁、发怒，脾气大',
              scores: { YIN_XU: 4, SHI_RE: 4, QI_YU: 3 }
            },
            {
              id: 'WZ008_D',
              text: '情绪敏感，容易受到惊吓',
              scores: { QI_XU: 4, QI_YU: 3, YIN_XU: 2 }
            },
            {
              id: 'WZ008_E',
              text: '情绪低落，对什么都没兴趣',
              scores: { QI_YU: 6, QI_XU: 4, YANG_XU: 3 }
            },
            {
              id: 'WZ008_F',
              text: '心烦不安，坐立不宁',
              scores: { YIN_XU: 5, SHI_RE: 4, QI_YU: 3 }
            }
          ]
        },
        {
          id: 'WZ009',
          text: '您是否有以下疼痛症状？',
          type: 'single',
          options: [
            {
              id: 'WZ009_A',
              text: '很少有疼痛症状',
              scores: { PING_HE: 0 }
            },
            {
              id: 'WZ009_B',
              text: '经常有刺痛感，固定部位疼痛',
              scores: { XUE_YU: 6 }
            },
            {
              id: 'WZ009_C',
              text: '疼痛游走不定，或胀痛',
              scores: { QI_YU: 5, QI_XU: 2 }
            },
            {
              id: 'WZ009_D',
              text: '隐隐作痛，喜欢按揉或热敷',
              scores: { QI_XU: 4, YANG_XU: 4 }
            },
            {
              id: 'WZ009_E',
              text: '头痛头晕，头重如裹',
              scores: { TAN_SHI: 5, SHI_RE: 3, QI_XU: 2 }
            }
          ]
        },
        {
          id: 'WZ010',
          text: '您女性月经情况如何？（男性或无月经者选A）',
          type: 'single',
          options: [
            {
              id: 'WZ010_A',
              text: '正常或无月经',
              scores: { PING_HE: 0 }
            },
            {
              id: 'WZ010_B',
              text: '月经色淡，量少，或延迟',
              scores: { QI_XU: 5, YANG_XU: 4, YIN_XU: 3 }
            },
            {
              id: 'WZ010_C',
              text: '月经色暗，有血块，痛经',
              scores: { XUE_YU: 6, QI_YU: 3, YANG_XU: 2 }
            },
            {
              id: 'WZ010_D',
              text: '月经提前，量多色红',
              scores: { YIN_XU: 4, SHI_RE: 4, QI_XU: 2 }
            },
            {
              id: 'WZ010_E',
              text: '经期乳房胀痛，情绪不稳定',
              scores: { QI_YU: 5, XUE_YU: 2 }
            },
            {
              id: 'WZ010_F',
              text: '带下量多，或色黄有异味',
              scores: { SHI_RE: 5, TAN_SHI: 4, QI_XU: 2 }
            }
          ]
        }
      ]
    },
    {
      id: 'QIE',
      code: 'QIE',
      name: '切诊（自我感觉）',
      description: '自我感觉的脉象、身体状态',
      icon: 'Hand',
      questions: [
        {
          id: 'Q001',
          text: '您平时的心跳感觉是怎样的？',
          type: 'single',
          options: [
            {
              id: 'Q001_A',
              text: '心跳平稳，没有不适',
              scores: { PING_HE: 0 }
            },
            {
              id: 'Q001_B',
              text: '经常心慌、心跳快，活动后更甚',
              scores: { QI_XU: 5, YIN_XU: 4, XUE_YU: 2 }
            },
            {
              id: 'Q001_C',
              text: '心跳缓慢，有时感到胸闷',
              scores: { YANG_XU: 5, XUE_YU: 4, TAN_SHI: 3 }
            },
            {
              id: 'Q001_D',
              text: '心跳不规则，时快时慢',
              scores: { QI_XU: 4, YIN_XU: 3, QI_YU: 3 }
            }
          ]
        },
        {
          id: 'Q002',
          text: '您的手脚温度是怎样的？',
          type: 'single',
          options: [
            {
              id: 'Q002_A',
              text: '手脚温度正常，温暖适宜',
              scores: { PING_HE: 0 }
            },
            {
              id: 'Q002_B',
              text: '手脚冰凉，冬天更严重',
              scores: { YANG_XU: 6, XUE_YU: 4, QI_XU: 3 }
            },
            {
              id: 'Q002_C',
              text: '手脚心发热，有时燥热',
              scores: { YIN_XU: 6, SHI_RE: 3 }
            },
            {
              id: 'Q002_D',
              text: '手脚有时凉有时热',
              scores: { QI_YU: 4, QI_XU: 2 }
            }
          ]
        },
        {
          id: 'Q003',
          text: '您的腹部感觉是怎样的？',
          type: 'single',
          options: [
            {
              id: 'Q003_A',
              text: '腹部舒适，没有不适',
              scores: { PING_HE: 0 }
            },
            {
              id: 'Q003_B',
              text: '腹部怕冷，喜欢热敷',
              scores: { YANG_XU: 5, QI_XU: 3 }
            },
            {
              id: 'Q003_C',
              text: '腹部胀满，嗳气或放屁后舒服',
              scores: { QI_YU: 5, TAN_SHI: 4 }
            },
            {
              id: 'Q003_D',
              text: '腹部灼热，喜欢吃凉的',
              scores: { SHI_RE: 5, YIN_XU: 3 }
            },
            {
              id: 'Q003_E',
              text: '腹部隐痛，按揉后舒服',
              scores: { QI_XU: 4, YANG_XU: 3 }
            }
          ]
        },
        {
          id: 'Q004',
          text: '您是否有过敏史或特殊体质？',
          type: 'single',
          options: [
            {
              id: 'Q004_A',
              text: '没有过敏史，体质正常',
              scores: { PING_HE: 0 }
            },
            {
              id: 'Q004_B',
              text: '有过敏性鼻炎、哮喘等过敏疾病',
              scores: { TE_BING: 6, QI_XU: 4, YANG_XU: 2 }
            },
            {
              id: 'Q004_C',
              text: '皮肤容易过敏，容易起皮疹',
              scores: { TE_BING: 5, SHI_RE: 4, YIN_XU: 2 }
            },
            {
              id: 'Q004_D',
              text: '对某些食物或药物过敏',
              scores: { TE_BING: 5, QI_XU: 3 }
            },
            {
              id: 'Q004_E',
              text: '有家族遗传病史',
              scores: { TE_BING: 4, YIN_XU: 2, QI_XU: 2 }
            }
          ]
        }
      ]
    }
  ]
}

export function getQuestionById(questionId) {
  for (const category of QUESTIONNAIRE_DATA.categories) {
    for (const question of category.questions) {
      if (question.id === questionId) {
        return question
      }
    }
  }
  return null
}

export function getOptionById(questionId, optionId) {
  const question = getQuestionById(questionId)
  if (question) {
    return question.options.find(o => o.id === optionId) || null
  }
  return null
}

export function getAllQuestions() {
  const questions = []
  for (const category of QUESTIONNAIRE_DATA.categories) {
    for (const question of category.questions) {
      questions.push({
        ...question,
        categoryId: category.id,
        categoryName: category.name
      })
    }
  }
  return questions
}
