-- 认知导航系统数据库初始化脚本
-- 创建时间: 2026-03-01
-- 创建者: 十五 (Fifteen)

-- 创建扩展
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";
CREATE EXTENSION IF NOT EXISTS "pg_trgm";
CREATE EXTENSION IF NOT EXISTS "btree_gin";

-- 创建用户表
CREATE TABLE users (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    username VARCHAR(50) UNIQUE NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    display_name VARCHAR(100),
    avatar_url VARCHAR(500),
    bio TEXT,
    expertise_levels JSONB DEFAULT '{}',
    learning_preferences JSONB DEFAULT '{}',
    cognitive_profile JSONB DEFAULT '{}',
    is_verified BOOLEAN DEFAULT FALSE,
    is_expert BOOLEAN DEFAULT FALSE,
    subscription_tier VARCHAR(20) DEFAULT 'free',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    last_login_at TIMESTAMP
);

-- 创建认知卡片表
CREATE TABLE cognitive_cards (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id UUID REFERENCES users(id) ON DELETE CASCADE,
    content TEXT NOT NULL,
    card_type VARCHAR(20) NOT NULL CHECK (card_type IN ('QUESTION', 'ANSWER', 'CONCEPT', 'EXAMPLE')),
    category VARCHAR(50) NOT NULL,
    topic VARCHAR(100) NOT NULL,
    authority_level VARCHAR(20) DEFAULT 'NORMAL' CHECK (authority_level IN ('BEGINNER', 'NORMAL', 'EXPERT', 'MASTER')),
    experience_context JSONB DEFAULT '{}',
    tags VARCHAR(50)[] DEFAULT '{}',
    difficulty_level INTEGER CHECK (difficulty_level BETWEEN 1 AND 10),
    is_public BOOLEAN DEFAULT TRUE,
    view_count INTEGER DEFAULT 0,
    like_count INTEGER DEFAULT 0,
    save_count INTEGER DEFAULT 0,
    branch_count INTEGER DEFAULT 0,
    metadata JSONB DEFAULT '{}',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 创建卡片关系表
CREATE TABLE card_relationships (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    source_card_id UUID REFERENCES cognitive_cards(id) ON DELETE CASCADE,
    target_card_id UUID REFERENCES cognitive_cards(id) ON DELETE CASCADE,
    relationship_type VARCHAR(30) NOT NULL CHECK (relationship_type IN (
        'ANSWER_TO', 'QUESTION_FROM', 'BRANCH_FROM', 'RELATED_TO',
        'PREREQUISITE', 'SIMILAR_TO', 'CONTRAST_WITH', 'EXAMPLE_OF'
    )),
    weight DECIMAL(3,2) DEFAULT 1.0 CHECK (weight BETWEEN 0 AND 1),
    user_id UUID REFERENCES users(id) ON DELETE SET NULL,
    metadata JSONB DEFAULT '{}',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 创建学习路径表
CREATE TABLE learning_paths (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id UUID REFERENCES users(id) ON DELETE CASCADE,
    title VARCHAR(200) NOT NULL,
    description TEXT,
    topic VARCHAR(100) NOT NULL,
    learning_mode VARCHAR(20) DEFAULT 'LEARNING' CHECK (learning_mode IN ('LEARNING', 'REVIEW', 'COMMUNITY')),
    status VARCHAR(20) DEFAULT 'ACTIVE' CHECK (status IN ('ACTIVE', 'COMPLETED', 'PAUSED', 'ARCHIVED')),
    card_order UUID[] DEFAULT '{}',
    current_card_index INTEGER DEFAULT 0,
    metrics JSONB DEFAULT '{}',
    settings JSONB DEFAULT '{}',
    is_template BOOLEAN DEFAULT FALSE,
    template_source UUID REFERENCES learning_paths(id) ON DELETE SET NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    completed_at TIMESTAMP
);

-- 创建学习会话表
CREATE TABLE learning_sessions (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id UUID REFERENCES users(id) ON DELETE CASCADE,
    path_id UUID REFERENCES learning_paths(id) ON DELETE CASCADE,
    session_type VARCHAR(20) DEFAULT 'MAIN' CHECK (session_type IN ('MAIN', 'BRANCH', 'REVIEW')),
    parent_session_id UUID REFERENCES learning_sessions(id) ON DELETE CASCADE,
    current_card_id UUID REFERENCES cognitive_cards(id) ON DELETE SET NULL,
    state JSONB DEFAULT '{}',
    interactions JSONB DEFAULT '[]',
    start_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    end_time TIMESTAMP,
    duration_seconds INTEGER,
    completion_rate DECIMAL(5,2) CHECK (completion_rate BETWEEN 0 AND 100)
);

-- 创建用户行为表
CREATE TABLE user_actions (
    id BIGSERIAL PRIMARY KEY,
    user_id UUID REFERENCES users(id) ON DELETE CASCADE,
    action_type VARCHAR(50) NOT NULL,
    target_type VARCHAR(50),
    target_id UUID,
    details JSONB DEFAULT '{}',
    ip_address INET,
    user_agent TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 创建专家模板表
CREATE TABLE expert_templates (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    expert_id UUID REFERENCES users(id) ON DELETE CASCADE,
    title VARCHAR(200) NOT NULL,
    description TEXT,
    category VARCHAR(50) NOT NULL,
    difficulty_range VARCHAR(20),
    card_structure JSONB NOT NULL,
    questioning_pattern JSONB DEFAULT '{}',
    pricing_model VARCHAR(20) DEFAULT 'FREE',
    price DECIMAL(10,2),
    purchase_count INTEGER DEFAULT 0,
    avg_rating DECIMAL(3,2) CHECK (avg_rating BETWEEN 0 AND 5),
    review_count INTEGER DEFAULT 0,
    is_approved BOOLEAN DEFAULT FALSE,
    approved_by UUID REFERENCES users(id) ON DELETE SET NULL,
    approved_at TIMESTAMP,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 创建索引
CREATE INDEX idx_users_email ON users(email);
CREATE INDEX idx_users_username ON users(username);
CREATE INDEX idx_users_expert ON users(is_expert) WHERE is_expert = TRUE;

CREATE INDEX idx_cards_user ON cognitive_cards(user_id);
CREATE INDEX idx_cards_topic ON cognitive_cards(topic);
CREATE INDEX idx_cards_type ON cognitive_cards(card_type);
CREATE INDEX idx_cards_tags ON cognitive_cards USING GIN(tags);
CREATE INDEX idx_cards_created ON cognitive_cards(created_at DESC);

CREATE INDEX idx_relationships_source ON card_relationships(source_card_id);
CREATE INDEX idx_relationships_target ON card_relationships(target_card_id);
CREATE INDEX idx_relationships_type ON card_relationships(relationship_type);
CREATE UNIQUE INDEX idx_relationships_unique ON card_relationships(source_card_id, target_card_id, relationship_type);

CREATE INDEX idx_paths_user ON learning_paths(user_id);
CREATE INDEX idx_paths_topic ON learning_paths(topic);
CREATE INDEX idx_paths_template ON learning_paths(is_template) WHERE is_template = TRUE;

CREATE INDEX idx_sessions_user ON learning_sessions(user_id);
CREATE INDEX idx_sessions_path ON learning_sessions(path_id);
CREATE INDEX idx_sessions_active ON learning_sessions(end_time) WHERE end_time IS NULL;

CREATE INDEX idx_actions_user ON user_actions(user_id);
CREATE INDEX idx_actions_type ON user_actions(action_type);
CREATE INDEX idx_actions_created ON user_actions(created_at DESC);

CREATE INDEX idx_templates_expert ON expert_templates(expert_id);
CREATE INDEX idx_templates_category ON expert_templates(category);
CREATE INDEX idx_templates_approved ON expert_templates(is_approved) WHERE is_approved = TRUE;

-- 插入测试数据
INSERT INTO users (username, email, password_hash, display_name, is_expert, bio) VALUES
    ('expert_zhang', 'expert.zhang@cogninav.com', '$2a$10$YourHashedPasswordHere', '张架构师', TRUE, '10年微服务架构经验，专注于分布式系统设计'),
    ('learner_li', 'learner.li@cogninav.com', '$2a$10$YourHashedPasswordHere', '李学习者', FALSE, 'Java开发者，正在学习微服务架构');

INSERT INTO cognitive_cards (user_id, content, card_type, category, topic, authority_level, tags) VALUES
    ((SELECT id FROM users WHERE username = 'expert_zhang'), 
     '在设计微服务时，如何保证数据一致性？', 'QUESTION', '技术', '微服务架构', 'EXPERT', ARRAY['微服务', '数据一致性', '架构设计']),
    ((SELECT id FROM users WHERE username = 'expert_zhang'), 
     '可以采用Saga模式或事件溯源模式来保证最终一致性。Saga模式通过一系列本地事务和补偿事务来管理分布式事务，而事件溯源则通过存储状态变化事件来重建状态。', 'ANSWER', '技术', '微服务架构', 'EXPERT', ARRAY['Saga模式', '事件溯源', '最终一致性']),
    ((SELECT id FROM users WHERE username = 'expert_zhang'), 
     '什么是领域驱动设计（DDD）？', 'QUESTION', '技术', '软件架构', 'EXPERT', ARRAY['DDD', '领域驱动设计', '架构']),
    ((SELECT id FROM users WHERE username = 'expert_zhang'), 
     '领域驱动设计是一种软件设计方法，强调以业务领域为核心，通过通用语言、限界上下文、实体、值对象等概念来构建复杂的业务系统。', 'ANSWER', '技术', '软件架构', 'EXPERT', ARRAY['DDD', '领域模型', '业务设计']);

INSERT INTO card_relationships (source_card_id, target_card_id, relationship_type) VALUES
    ((SELECT id FROM cognitive_cards WHERE content LIKE '%如何保证数据一致性%'),
     (SELECT id FROM cognitive_cards WHERE content LIKE '%Saga模式%'),
     'ANSWER_TO'),
    ((SELECT id FROM cognitive_cards WHERE content LIKE '%什么是领域驱动设计%'),
     (SELECT id FROM cognitive_cards WHERE content LIKE '%领域驱动设计是一种软件设计方法%'),
     'ANSWER_TO');

-- 输出初始化完成信息
SELECT '数据库初始化完成！' AS message;