-- ============================================
-- 悬丝诊脉 - 线上中医体质辨识与食疗推荐系统
-- 数据库初始化脚本
-- ============================================

-- 创建数据库
CREATE DATABASE IF NOT EXISTS xianshangzhongyi CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE xianshangzhongyi;

-- ============================================
-- 1. 体质类型表 - 九种中医体质
-- ============================================
CREATE TABLE IF NOT EXISTS constitution_type (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    code VARCHAR(20) NOT NULL UNIQUE COMMENT '体质编码',
    name VARCHAR(50) NOT NULL COMMENT '体质名称',
    description TEXT COMMENT '体质描述',
    characteristics TEXT COMMENT '体质特征',
    tendency TEXT COMMENT '发病倾向',
    adaptability TEXT COMMENT '适应能力',
    is_default TINYINT(1) DEFAULT 0 COMMENT '是否为默认体质（平和质）',
    sort_order INT DEFAULT 0 COMMENT '排序',
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT(1) DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='体质类型表';

-- ============================================
-- 2. 问题分类表 - 望闻问切分类
-- ============================================
CREATE TABLE IF NOT EXISTS question_category (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    code VARCHAR(20) NOT NULL UNIQUE COMMENT '分类编码',
    name VARCHAR(50) NOT NULL COMMENT '分类名称（望、闻、问、切）',
    description VARCHAR(200) COMMENT '分类描述',
    sort_order INT DEFAULT 0 COMMENT '排序',
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT(1) DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='问题分类表';

-- ============================================
-- 3. 问题表
-- ============================================
CREATE TABLE IF NOT EXISTS question (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    category_id BIGINT NOT NULL COMMENT '问题分类ID',
    question_text TEXT NOT NULL COMMENT '问题内容',
    question_type VARCHAR(20) DEFAULT 'SINGLE' COMMENT '问题类型：SINGLE单选，MULTI多选',
    sort_order INT DEFAULT 0 COMMENT '排序',
    is_active TINYINT(1) DEFAULT 1 COMMENT '是否启用',
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT(1) DEFAULT 0,
    FOREIGN KEY (category_id) REFERENCES question_category(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='问题表';

-- ============================================
-- 4. 问题选项表
-- ============================================
CREATE TABLE IF NOT EXISTS question_option (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    question_id BIGINT NOT NULL COMMENT '问题ID',
    option_text VARCHAR(200) NOT NULL COMMENT '选项内容',
    option_value INT DEFAULT 0 COMMENT '选项分值',
    sort_order INT DEFAULT 0 COMMENT '排序',
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT(1) DEFAULT 0,
    FOREIGN KEY (question_id) REFERENCES question(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='问题选项表';

-- ============================================
-- 5. 判定规则表
-- ============================================
CREATE TABLE IF NOT EXISTS judgment_rule (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    constitution_id BIGINT NOT NULL COMMENT '体质类型ID',
    rule_name VARCHAR(100) NOT NULL COMMENT '规则名称',
    rule_type VARCHAR(20) DEFAULT 'SCORE' COMMENT '规则类型：SCORE分值规则，LOGIC逻辑规则',
    min_score INT DEFAULT 0 COMMENT '最低分值',
    max_score INT DEFAULT 0 COMMENT '最高分值',
    rule_expression TEXT COMMENT '规则表达式（JSON格式）',
    description TEXT COMMENT '规则描述',
    priority INT DEFAULT 0 COMMENT '优先级',
    is_active TINYINT(1) DEFAULT 1 COMMENT '是否启用',
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT(1) DEFAULT 0,
    FOREIGN KEY (constitution_id) REFERENCES constitution_type(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='判定规则表';

-- ============================================
-- 6. 食疗方表
-- ============================================
CREATE TABLE IF NOT EXISTS diet_therapy (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    constitution_id BIGINT NOT NULL COMMENT '体质类型ID',
    name VARCHAR(100) NOT NULL COMMENT '食疗方名称',
    image_url VARCHAR(500) COMMENT '图片URL',
    ingredients TEXT COMMENT '食材清单',
    method TEXT COMMENT '做法',
    effect TEXT COMMENT '功效',
    suitable_crowd VARCHAR(200) COMMENT '适宜人群',
    taboo VARCHAR(200) COMMENT '禁忌',
    sort_order INT DEFAULT 0 COMMENT '排序',
    is_recommended TINYINT(1) DEFAULT 0 COMMENT '是否为推荐食疗方',
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT(1) DEFAULT 0,
    FOREIGN KEY (constitution_id) REFERENCES constitution_type(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='食疗方表';

-- ============================================
-- 7. 用户记录表
-- ============================================
CREATE TABLE IF NOT EXISTS user_record (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT COMMENT '用户ID（可空，用于匿名用户）',
    user_name VARCHAR(100) COMMENT '用户名称',
    age INT COMMENT '年龄',
    gender VARCHAR(10) COMMENT '性别',
    total_score INT DEFAULT 0 COMMENT '总得分',
    primary_constitution_id BIGINT COMMENT '主要体质ID',
    secondary_constitution_ids VARCHAR(200) COMMENT '兼夹体质ID列表，逗号分隔',
    answers JSON COMMENT '答题详情JSON',
    report_content TEXT COMMENT '报告内容',
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT(1) DEFAULT 0,
    FOREIGN KEY (primary_constitution_id) REFERENCES constitution_type(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户记录表';

-- ============================================
-- 8. 管理员表
-- ============================================
CREATE TABLE IF NOT EXISTS admin (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
    password VARCHAR(255) NOT NULL COMMENT '密码（加密）',
    real_name VARCHAR(50) COMMENT '真实姓名',
    email VARCHAR(100) COMMENT '邮箱',
    phone VARCHAR(20) COMMENT '电话',
    role VARCHAR(20) DEFAULT 'ADMIN' COMMENT '角色：ADMIN管理员，SUPER_ADMIN超级管理员',
    is_active TINYINT(1) DEFAULT 1 COMMENT '是否启用',
    last_login_time TIMESTAMP NULL COMMENT '最后登录时间',
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    deleted TINYINT(1) DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='管理员表';

-- ============================================
-- 初始化基础数据
-- ============================================

-- 插入九种体质类型
INSERT INTO constitution_type (code, name, description, characteristics, tendency, adaptability, is_default, sort_order) VALUES
('PING_HE', '平和质', '阴阳气血调和，以体态适中、面色红润、精力充沛等为主要特征', '体形匀称健壮，面色、肤色润泽，头发稠密有光泽，目光有神，鼻色明润，嗅觉通利，唇色红润，不易疲劳，精力充沛，耐受寒热，睡眠良好，胃纳佳，二便正常，舌色淡红，苔薄白，脉和缓有力', '平素患病较少', '对自然环境和社会环境适应能力较强', 1, 1),
('QI_XU', '气虚质', '元气不足，以疲乏、气短、自汗等气虚表现为主要特征', '肌肉松软不实，平素语音低弱，气短懒言，容易疲乏，精神不振，易出汗，舌淡红，舌边有齿痕，脉弱', '易患感冒、内脏下垂等病，病后康复缓慢', '不耐受风、寒、暑、湿邪', 0, 2),
('YANG_XU', '阳虚质', '阳气不足，以畏寒怕冷、手足不温等虚寒表现为主要特征', '肌肉松软不实，平素畏冷，手足不温，喜热饮食，精神不振，舌淡胖嫩，脉沉迟', '易患痰饮、肿胀、泄泻等病，感邪易从寒化', '耐夏不耐冬，易感风、寒、湿邪', 0, 3),
('YIN_XU', '阴虚质', '阴液亏少，以口燥咽干、手足心热等虚热表现为主要特征', '体形偏瘦，手足心热，口燥咽干，鼻微干，喜冷饮，大便干燥，舌红少津，脉细数', '易患虚劳、失精、不寐等病，感邪易从热化', '耐冬不耐夏，不耐受暑、热、燥邪', 0, 4),
('TAN_SHI', '痰湿质', '痰湿凝聚，以形体肥胖、腹部肥满、口黏苔腻等痰湿表现为主要特征', '体形肥胖，腹部肥满松软，面部皮肤油脂较多，多汗且黏，胸闷，痰多，口黏腻或甜，喜食肥甘甜黏，苔腻，脉滑', '易患消渴、中风、胸痹等病', '对梅雨季节及湿重环境适应能力差', 0, 5),
('SHI_RE', '湿热质', '湿热内蕴，以面垢油光、口苦、苔黄腻等湿热表现为主要特征', '形体中等或偏瘦，面垢油光，易生痤疮，口苦口干，身重困倦，大便黏滞不畅或燥结，小便短黄，男性易阴囊潮湿，女性易带下增多，舌质偏红，苔黄腻，脉滑数', '易患疮疖、黄疸、热淋等病', '对夏末秋初湿热气候，湿重或气温偏高环境较难适应', 0, 6),
('XUE_YU', '血瘀质', '血行不畅，以肤色晦黯、舌质紫黯等血瘀表现为主要特征', '胖瘦均见，肤色晦黯，色素沉着，容易出现瘀斑，口唇黯淡，舌黯或有瘀点，舌下络脉紫黯或增粗，脉涩', '易患癥瘕及痛证、血证等', '不耐受寒邪', 0, 7),
('QI_YU', '气郁质', '气机郁滞，以神情抑郁、忧虑脆弱等气郁表现为主要特征', '形体瘦者为多，神情抑郁，情感脆弱，烦闷不乐，舌淡红，苔薄白，脉弦', '易患脏躁、梅核气、百合病及郁证等', '对精神刺激适应能力较差，不适应阴雨天气', 0, 8),
('TE_BING', '特禀质', '先天失常，以生理缺陷、过敏反应等为主要特征', '过敏体质者一般无特殊，先天禀赋异常者或有畸形，或有生理缺陷，过敏体质者常见哮喘、风团、咽痒、鼻塞、喷嚏等，患遗传性疾病者有垂直遗传、先天性、家族性特征，患胎传性疾病者具有母体影响胎儿个体生长发育及相关疾病特征', '过敏体质者易患哮喘、荨麻疹、花粉症及药物过敏等，遗传性疾病如血友病、先天愚型等，胎传性疾病如五迟、五软、解颅、胎惊等', '适应能力差，如过敏体质者对易致过敏季节适应能力差，易引发宿疾', 0, 9);

-- 插入问题分类（望闻问切）
INSERT INTO question_category (code, name, description, sort_order) VALUES
('WANG', '望诊', '包括舌象、面色、形体等观察', 1),
('WEN', '闻诊', '包括声音、气味等听闻', 2),
('WEN_ZHEN', '问诊', '包括症状、生活习惯等询问', 3),
('QIE', '切诊', '包括脉象、触诊等（简化版）', 4);

-- 插入管理员（密码：admin123，使用BCrypt加密）
INSERT INTO admin (username, password, real_name, role, is_active) VALUES
('admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iAt6Z5E', '系统管理员', 'SUPER_ADMIN', 1);

-- ============================================
-- 插入示例问题（望诊部分）
-- ============================================

-- 望诊 - 问题1：舌象
INSERT INTO question (category_id, question_text, question_type, sort_order, is_active) VALUES
(1, '您的舌象是怎样的？', 'SINGLE', 1, 1);

-- 舌象问题的选项
INSERT INTO question_option (question_id, option_text, option_value, sort_order) VALUES
(1, '舌色淡红，苔薄白', 0, 1),
(1, '舌质淡白，舌边有齿痕', 5, 2),
(1, '舌质红，少苔或无苔', 3, 3),
(1, '舌质紫暗或有瘀斑', 4, 4),
(1, '舌苔厚腻或黄腻', 3, 5);

-- 望诊 - 问题2：面色
INSERT INTO question (category_id, question_text, question_type, sort_order, is_active) VALUES
(1, '您的面色通常是怎样的？', 'SINGLE', 2, 1);

INSERT INTO question_option (question_id, option_text, option_value, sort_order) VALUES
(2, '面色红润有光泽', 0, 1),
(2, '面色苍白或萎黄', 5, 2),
(2, '面色潮红或两颧发红', 3, 3),
(2, '面色晦暗或有色素沉着', 4, 4),
(2, '面色油腻发黄', 3, 5);

-- 望诊 - 问题3：形体
INSERT INTO question (category_id, question_text, question_type, sort_order, is_active) VALUES
(1, '您的体型是怎样的？', 'SINGLE', 3, 1);

INSERT INTO question_option (question_id, option_text, option_value, sort_order) VALUES
(3, '体型匀称健壮', 0, 1),
(3, '肌肉松软不实', 3, 2),
(3, '体型偏瘦', 2, 3),
(3, '体型肥胖，腹部松软', 4, 4),
(3, '体型中等或偏瘦但结实', 0, 5);

-- ============================================
-- 插入示例问题（闻诊部分）
-- ============================================

-- 闻诊 - 问题1：声音
INSERT INTO question (category_id, question_text, question_type, sort_order, is_active) VALUES
(2, '您说话的声音是怎样的？', 'SINGLE', 1, 1);

INSERT INTO question_option (question_id, option_text, option_value, sort_order) VALUES
(4, '声音洪亮有力', 0, 1),
(4, '声音低微，懒言少语', 5, 2),
(4, '声音高亢，容易急躁', 2, 3),
(4, '说话时喜欢叹气', 3, 4);

-- 闻诊 - 问题2：口气
INSERT INTO question (category_id, question_text, question_type, sort_order, is_active) VALUES
(2, '您平时是否有口气问题？', 'SINGLE', 2, 1);

INSERT INTO question_option (question_id, option_text, option_value, sort_order) VALUES
(5, '没有明显口气', 0, 1),
(5, '经常有口臭或口苦', 4, 2),
(5, '偶尔有口气', 1, 3),
(5, '口淡无味', 2, 4);

-- ============================================
-- 插入示例问题（问诊部分）
-- ============================================

-- 问诊 - 问题1：精力状态
INSERT INTO question (category_id, question_text, question_type, sort_order, is_active) VALUES
(3, '您平时的精力状态如何？', 'SINGLE', 1, 1);

INSERT INTO question_option (question_id, option_text, option_value, sort_order) VALUES
(6, '精力充沛，不易疲劳', 0, 1),
(6, '容易疲乏，精神不振', 5, 2),
(6, '精神尚可，但下午容易犯困', 2, 3),
(6, '烦躁不安，容易激动', 3, 4),
(6, '情绪低落，容易忧郁', 3, 5);

-- 问诊 - 问题2：寒热感觉
INSERT INTO question (category_id, question_text, question_type, sort_order, is_active) VALUES
(3, '您对寒热的感觉是怎样的？', 'SINGLE', 2, 1);

INSERT INTO question_option (question_id, option_text, option_value, sort_order) VALUES
(7, '寒热适中，耐受能力强', 0, 1),
(7, '平时怕冷，手脚冰凉', 5, 2),
(7, '平时怕热，手脚心发热', 4, 3),
(7, '有时怕冷有时怕热', 2, 4);

-- 问诊 - 问题3：出汗情况
INSERT INTO question (category_id, question_text, question_type, sort_order, is_active) VALUES
(3, '您的出汗情况如何？', 'SINGLE', 3, 1);

INSERT INTO question_option (question_id, option_text, option_value, sort_order) VALUES
(8, '出汗正常，活动后才出汗', 0, 1),
(8, '稍微活动就出汗，平时也容易出汗', 4, 2),
(8, '夜间睡觉时出汗（盗汗）', 3, 3),
(8, '出汗较多，且感觉黏腻', 3, 4);

-- 问诊 - 问题4：睡眠情况
INSERT INTO question (category_id, question_text, question_type, sort_order, is_active) VALUES
(3, '您的睡眠质量如何？', 'SINGLE', 4, 1);

INSERT INTO question_option (question_id, option_text, option_value, sort_order) VALUES
(9, '睡眠良好，入睡快，醒后精神好', 0, 1),
(9, '容易入睡，但睡眠较浅，容易醒', 2, 2),
(9, '入睡困难，多梦易醒', 3, 3),
(9, '睡眠尚可，但醒后仍感疲倦', 2, 4),
(9, '嗜睡，总是想睡觉', 2, 5);

-- 问诊 - 问题5：饮食情况
INSERT INTO question (category_id, question_text, question_type, sort_order, is_active) VALUES
(3, '您的饮食习惯和食欲如何？', 'SINGLE', 5, 1);

INSERT INTO question_option (question_id, option_text, option_value, sort_order) VALUES
(10, '食欲良好，饮食规律', 0, 1),
(10, '食欲不振，容易腹胀', 3, 2),
(10, '食欲旺盛，容易饥饿', 2, 3),
(10, '喜欢吃甜食、油腻食物', 3, 4),
(10, '喜欢吃辛辣、热性食物', 2, 5);

-- 问诊 - 问题6：二便情况
INSERT INTO question (category_id, question_text, question_type, sort_order, is_active) VALUES
(3, '您的大小便情况如何？', 'SINGLE', 6, 1);

INSERT INTO question_option (question_id, option_text, option_value, sort_order) VALUES
(11, '二便正常，排便规律', 0, 1),
(11, '大便稀溏，容易腹泻', 3, 2),
(11, '大便干燥，容易便秘', 3, 3),
(11, '大便黏滞不爽', 4, 4),
(11, '小便频繁或色黄', 2, 5);

-- 问诊 - 问题7：情绪状态
INSERT INTO question (category_id, question_text, question_type, sort_order, is_active) VALUES
(3, '您平时的情绪状态如何？', 'SINGLE', 7, 1);

INSERT INTO question_option (question_id, option_text, option_value, sort_order) VALUES
(12, '情绪稳定，心情舒畅', 0, 1),
(12, '容易忧郁、焦虑，喜欢叹气', 4, 2),
(12, '容易急躁、发怒', 3, 3),
(12, '情绪敏感，容易受到惊吓', 2, 4);

-- ============================================
-- 插入示例问题（切诊部分 - 简化版）
-- ============================================

-- 切诊 - 问题1：身体不适
INSERT INTO question (category_id, question_text, question_type, sort_order, is_active) VALUES
(4, '您是否有以下身体不适？（可多选）', 'MULTI', 1, 1);

INSERT INTO question_option (question_id, option_text, option_value, sort_order) VALUES
(13, '没有明显不适', 0, 1),
(13, '经常头晕、心慌', 3, 2),
(13, '身体某些部位有刺痛感', 4, 3),
(13, '胸胁胀满或疼痛', 3, 4),
(13, '关节酸痛或沉重', 2, 5);

-- ============================================
-- 插入判定规则
-- ============================================

-- 平和质判定规则
INSERT INTO judgment_rule (constitution_id, rule_name, rule_type, min_score, max_score, description, priority, is_active) VALUES
(1, '平和质 - 总体评分低', 'SCORE', 0, 15, '总分低于15分，判定为平和质', 1, 1);

-- 气虚质判定规则
INSERT INTO judgment_rule (constitution_id, rule_name, rule_type, min_score, max_score, description, priority, is_active) VALUES
(2, '气虚质 - 疲乏、气短相关', 'SCORE', 5, 100, '疲乏、气短、自汗等表现', 2, 1);

-- 阳虚质判定规则
INSERT INTO judgment_rule (constitution_id, rule_name, rule_type, min_score, max_score, description, priority, is_active) VALUES
(3, '阳虚质 - 畏寒怕冷相关', 'SCORE', 5, 100, '畏寒怕冷、手足不温等表现', 2, 1);

-- 阴虚质判定规则
INSERT INTO judgment_rule (constitution_id, rule_name, rule_type, min_score, max_score, description, priority, is_active) VALUES
(4, '阴虚质 - 口干舌燥相关', 'SCORE', 5, 100, '口燥咽干、手足心热等表现', 2, 1);

-- 痰湿质判定规则
INSERT INTO judgment_rule (constitution_id, rule_name, rule_type, min_score, max_score, description, priority, is_active) VALUES
(5, '痰湿质 - 肥胖黏腻相关', 'SCORE', 5, 100, '形体肥胖、腹部肥满、口黏苔腻等表现', 2, 1);

-- 湿热质判定规则
INSERT INTO judgment_rule (constitution_id, rule_name, rule_type, min_score, max_score, description, priority, is_active) VALUES
(6, '湿热质 - 油光口苦相关', 'SCORE', 5, 100, '面垢油光、口苦、苔黄腻等表现', 2, 1);

-- 血瘀质判定规则
INSERT INTO judgment_rule (constitution_id, rule_name, rule_type, min_score, max_score, description, priority, is_active) VALUES
(7, '血瘀质 - 晦暗瘀斑相关', 'SCORE', 5, 100, '肤色晦黯、舌质紫黯等表现', 2, 1);

-- 气郁质判定规则
INSERT INTO judgment_rule (constitution_id, rule_name, rule_type, min_score, max_score, description, priority, is_active) VALUES
(8, '气郁质 - 抑郁忧虑相关', 'SCORE', 5, 100, '神情抑郁、忧虑脆弱等表现', 2, 1);

-- ============================================
-- 插入食疗方数据
-- ============================================

-- 气虚质食疗方
INSERT INTO diet_therapy (constitution_id, name, ingredients, method, effect, suitable_crowd, taboo, sort_order, is_recommended) VALUES
(2, '黄芪炖鸡', '黄芪30克，母鸡1只（约500克），生姜、葱、盐、料酒适量', '1. 将母鸡宰杀去毛及内脏，洗净切块；\n2. 黄芪用纱布包好，与鸡块一同放入砂锅中；\n3. 加入适量清水，放入生姜、葱、料酒；\n4. 先用大火煮沸，再用小火炖煮2-3小时；\n5. 取出黄芪药包，加盐调味即可。', '益气健脾，补养气血。适用于气虚质者，症见气短乏力、容易疲劳、易感冒等。', '气虚质者，脾胃虚弱者', '感冒发热期间不宜食用，阴虚火旺者慎食', 1, 1);

INSERT INTO diet_therapy (constitution_id, name, ingredients, method, effect, suitable_crowd, taboo, sort_order, is_recommended) VALUES
(2, '党参大枣粥', '党参20克，大枣10枚，粳米100克，冰糖适量', '1. 党参洗净切片，大枣去核洗净，粳米淘洗干净；\n2. 将党参、大枣、粳米一同放入锅中；\n3. 加入适量清水，大火煮沸后改用小火煮粥；\n4. 粥熟后加入冰糖调味即可。', '补中益气，养血安神。适用于气虚质者，症见气短懒言、食欲不振、面色萎黄等。', '气虚质者，气血不足者', '湿热内盛者慎食，糖尿病患者不加冰糖', 2, 1);

-- 阳虚质食疗方
INSERT INTO diet_therapy (constitution_id, name, ingredients, method, effect, suitable_crowd, taboo, sort_order, is_recommended) VALUES
(3, '当归生姜羊肉汤', '当归20克，生姜30克，羊肉500克，黄酒、调料适量', '1. 羊肉洗净切块，用开水焯去血水；\n2. 当归洗净切片，生姜切片；\n3. 将羊肉、当归、生姜放入砂锅中，加入适量清水和黄酒；\n4. 大火煮沸后改用小火炖煮1-2小时；\n5. 加盐等调料调味即可。', '温阳散寒，补血调经。适用于阳虚质者，症见畏寒怕冷、手足不温、小腹冷痛等。', '阳虚质者，虚寒体质者', '阴虚火旺者忌用，感冒发热期间不宜食用', 1, 1);

INSERT INTO diet_therapy (constitution_id, name, ingredients, method, effect, suitable_crowd, taboo, sort_order, is_recommended) VALUES
(3, '韭菜炒虾仁', '韭菜200克，虾仁150克，生姜、蒜、盐、料酒适量', '1. 韭菜洗净切段，虾仁洗净沥干；\n2. 热锅放油，放入生姜、蒜爆香；\n3. 放入虾仁翻炒，加料酒去腥；\n4. 虾仁变色后加入韭菜快速翻炒；\n5. 加盐调味即可出锅。', '温补肾阳，益精壮阳。适用于阳虚质者，症见腰膝酸软、畏寒肢冷、性功能减退等。', '阳虚质者，肾阳虚者', '阴虚火旺者慎食，过敏体质者慎食虾仁', 2, 1);

-- 阴虚质食疗方
INSERT INTO diet_therapy (constitution_id, name, ingredients, method, effect, suitable_crowd, taboo, sort_order, is_recommended) VALUES
(4, '银耳百合莲子羹', '银耳20克，百合30克，莲子30克，冰糖适量', '1. 银耳用温水泡发，去蒂撕成小朵；\n2. 百合、莲子洗净，莲子去心；\n3. 将银耳、百合、莲子放入砂锅中，加入适量清水；\n4. 大火煮沸后改用小火炖煮1-2小时；\n5. 加入冰糖调味即可。', '滋阴润肺，养心安神。适用于阴虚质者，症见口干咽燥、手足心热、失眠多梦等。', '阴虚质者，肺燥干咳者', '脾胃虚寒者慎食，糖尿病患者不加冰糖', 1, 1);

INSERT INTO diet_therapy (constitution_id, name, ingredients, method, effect, suitable_crowd, taboo, sort_order, is_recommended) VALUES
(4, '麦冬沙参炖鸭', '麦冬20克，沙参20克，老鸭1只（约750克），生姜、盐适量', '1. 老鸭宰杀去毛及内脏，洗净切块；\n2. 麦冬、沙参洗净，生姜切片；\n3. 将老鸭、麦冬、沙参、生姜放入砂锅中；\n4. 加入适量清水，大火煮沸后改用小火炖煮2-3小时；\n5. 加盐调味即可。', '滋阴养胃，清热生津。适用于阴虚质者，症见口干舌燥、咽喉干燥、大便干燥等。', '阴虚质者，胃阴不足者', '脾胃虚寒者慎食，感冒期间不宜食用', 2, 1);

-- 痰湿质食疗方
INSERT INTO diet_therapy (constitution_id, name, ingredients, method, effect, suitable_crowd, taboo, sort_order, is_recommended) VALUES
(5, '薏米红豆粥', '薏米50克，红豆50克，粳米50克，冰糖适量', '1. 薏米、红豆洗净，用清水浸泡2-3小时；\n2. 粳米淘洗干净；\n3. 将薏米、红豆、粳米一同放入锅中，加入适量清水；\n4. 大火煮沸后改用小火煮粥；\n5. 粥熟后加入冰糖调味即可。', '健脾利湿，化痰祛湿。适用于痰湿质者，症见形体肥胖、腹部肥满、舌苔厚腻等。', '痰湿质者，水肿者', '孕妇慎食薏米，阴虚津液不足者慎食', 1, 1);

INSERT INTO diet_therapy (constitution_id, name, ingredients, method, effect, suitable_crowd, taboo, sort_order, is_recommended) VALUES
(5, '陈皮萝卜汤', '陈皮10克，白萝卜500克，生姜、盐适量', '1. 陈皮用温水泡软，白萝卜洗净切块；\n2. 锅中放入适量清水，加入陈皮、白萝卜、生姜；\n3. 大火煮沸后改用小火炖煮30-40分钟；\n4. 加盐调味即可。', '理气化痰，消食化积。适用于痰湿质者，症见胸闷痰多、食欲不振、腹胀等。', '痰湿质者，消化不良者', '气虚者慎食，脾胃虚寒者不宜多食白萝卜', 2, 1);

-- 湿热质食疗方
INSERT INTO diet_therapy (constitution_id, name, ingredients, method, effect, suitable_crowd, taboo, sort_order, is_recommended) VALUES
(6, '冬瓜薏米排骨汤', '冬瓜500克，薏米30克，排骨300克，生姜、盐适量', '1. 排骨洗净切块，用开水焯去血水；\n2. 冬瓜去皮去籽切块，薏米洗净浸泡；\n3. 将排骨、薏米、生姜放入砂锅中，加入适量清水；\n4. 大火煮沸后改用小火炖煮1小时；\n5. 加入冬瓜继续炖煮30分钟，加盐调味即可。', '清热利湿，健脾消肿。适用于湿热质者，症见面垢油光、口苦口干、身体困重等。', '湿热质者，水肿者', '脾胃虚寒者慎食，孕妇慎食薏米', 1, 1);

INSERT INTO diet_therapy (constitution_id, name, ingredients, method, effect, suitable_crowd, taboo, sort_order, is_recommended) VALUES
(6, '绿豆莲子汤', '绿豆50克，莲子30克，冰糖适量', '1. 绿豆、莲子洗净，莲子去心；\n2. 将绿豆、莲子放入锅中，加入适量清水；\n3. 大火煮沸后改用小火煮至绿豆开花、莲子软烂；\n4. 加入冰糖调味即可。', '清热解毒，养心安神。适用于湿热质者，症见痤疮频发、口干口苦、心烦失眠等。', '湿热质者，心火旺盛者', '脾胃虚寒者慎食，糖尿病患者不加冰糖', 2, 1);

-- 血瘀质食疗方
INSERT INTO diet_therapy (constitution_id, name, ingredients, method, effect, suitable_crowd, taboo, sort_order, is_recommended) VALUES
(7, '桃仁红花炖鸡', '桃仁10克，红花6克，鸡肉300克，生姜、盐适量', '1. 鸡肉洗净切块，桃仁、红花洗净；\n2. 将鸡肉、桃仁、红花、生姜放入砂锅中；\n3. 加入适量清水，大火煮沸后改用小火炖煮1-2小时；\n4. 加盐调味即可。', '活血化瘀，通络止痛。适用于血瘀质者，症见肤色晦暗、口唇紫暗、月经有血块等。', '血瘀质者，痛经者', '孕妇忌用，月经过多者经期不宜食用', 1, 1);

INSERT INTO diet_therapy (constitution_id, name, ingredients, method, effect, suitable_crowd, taboo, sort_order, is_recommended) VALUES
(7, '三七丹参炖瘦肉', '三七粉3克，丹参15克，猪瘦肉200克，生姜、盐适量', '1. 猪瘦肉洗净切块，丹参洗净切片；\n2. 将猪瘦肉、丹参、生姜放入砂锅中，加入适量清水；\n3. 大火煮沸后改用小火炖煮1-2小时；\n4. 加入三七粉搅匀，加盐调味即可。', '活血化瘀，理气止痛。适用于血瘀质者，症见胸闷胸痛、心悸失眠、舌质紫暗等。', '血瘀质者，心脑血管疾病患者', '孕妇忌用，出血性疾病患者慎食', 2, 1);

-- 气郁质食疗方
INSERT INTO diet_therapy (constitution_id, name, ingredients, method, effect, suitable_crowd, taboo, sort_order, is_recommended) VALUES
(8, '玫瑰茉莉花茶', '玫瑰花10克，茉莉花5克，绿茶3克', '1. 将玫瑰花、茉莉花、绿茶放入杯中；\n2. 用沸水冲泡，加盖焖5-10分钟；\n3. 可反复冲泡2-3次，代茶饮用。', '疏肝解郁，理气调中。适用于气郁质者，症见神情抑郁、胸闷不舒、喜叹息等。', '气郁质者，肝气郁结者', '孕妇慎食玫瑰花，经期量多者慎用', 1, 1);

INSERT INTO diet_therapy (constitution_id, name, ingredients, method, effect, suitable_crowd, taboo, sort_order, is_recommended) VALUES
(8, '陈皮佛手粥', '陈皮10克，佛手15克，粳米100克，冰糖适量', '1. 陈皮、佛手洗净，用纱布包好；\n2. 粳米淘洗干净，放入锅中；\n3. 加入药包和适量清水，大火煮沸后改用小火煮粥；\n4. 粥熟后取出药包，加入冰糖调味即可。', '疏肝理气，和胃止痛。适用于气郁质者，症见情绪抑郁、胃脘胀痛、食欲不振等。', '气郁质者，肝胃不和者', '气虚者慎食，阴虚火旺者慎用', 2, 1);

-- 特禀质食疗方
INSERT INTO diet_therapy (constitution_id, name, ingredients, method, effect, suitable_crowd, taboo, sort_order, is_recommended) VALUES
(9, '黄芪防风炖猪肺', '黄芪20克，防风10克，猪肺1具，生姜、盐适量', '1. 猪肺洗净切块，用清水反复冲洗去血水；\n2. 黄芪、防风洗净，生姜切片；\n3. 将猪肺、黄芪、防风、生姜放入砂锅中；\n4. 加入适量清水，大火煮沸后改用小火炖煮2小时；\n5. 加盐调味即可。', '益气固表，祛风止痒。适用于特禀质者，尤其是过敏体质者，可增强机体抵抗力。', '特禀质者，过敏体质者', '感冒发热期间不宜食用，阴虚火旺者慎食', 1, 1);

INSERT INTO diet_therapy (constitution_id, name, ingredients, method, effect, suitable_crowd, taboo, sort_order, is_recommended) VALUES
(9, '灵芝红枣炖鸡', '灵芝20克，红枣10枚，鸡肉300克，生姜、盐适量', '1. 灵芝洗净切片，红枣去核洗净，鸡肉洗净切块；\n2. 将鸡肉、灵芝、红枣、生姜放入砂锅中；\n3. 加入适量清水，大火煮沸后改用小火炖煮2小时；\n4. 加盐调味即可。', '扶正固本，增强体质。适用于特禀质者，可调节免疫功能，减少过敏反应。', '特禀质者，体质虚弱者', '感冒发热期间不宜食用，实证者慎食', 2, 1);

-- 平和质食疗方（保健方）
INSERT INTO diet_therapy (constitution_id, name, ingredients, method, effect, suitable_crowd, taboo, sort_order, is_recommended) VALUES
(1, '山药莲子粥', '山药50克，莲子30克，粳米100克，冰糖适量', '1. 山药去皮洗净切块，莲子去心洗净，粳米淘洗干净；\n2. 将山药、莲子、粳米放入锅中，加入适量清水；\n3. 大火煮沸后改用小火煮粥至软烂；\n4. 加入冰糖调味即可。', '健脾益气，养心安神。平和质者日常保健食用，可增强体质，延缓衰老。', '平和质者，脾胃虚弱者', '感冒期间不宜食用，糖尿病患者不加冰糖', 1, 1);

INSERT INTO diet_therapy (constitution_id, name, ingredients, method, effect, suitable_crowd, taboo, sort_order, is_recommended) VALUES
(1, '四神汤', '茯苓15克，山药15克，莲子15克，芡实15克，猪小肠或瘦肉适量', '1. 茯苓、山药、莲子、芡实洗净浸泡；\n2. 猪小肠或瘦肉洗净切块，用开水焯去血水；\n3. 将所有材料放入砂锅中，加入适量清水；\n4. 大火煮沸后改用小火炖煮1-2小时；\n5. 加盐调味即可。', '健脾祛湿，调养气血。平和质者日常调养佳品，可增强脾胃功能，提高免疫力。', '平和质者，脾胃功能较弱者', '感冒发热期间不宜食用', 2, 1);
