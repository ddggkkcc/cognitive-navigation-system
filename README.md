# 认知导航系统 (Cognitive Navigation System)

## 🎯 项目简介

**核心理念**："一个人很难问出认知以外的问题"

认知导航系统是一个帮助用户发现认知盲点、突破思维边界的智能导航平台。通过卡片式思维导图、智能追问系统和双向学习模式，让用户能够发现自己的认知边界并突破它。

## ✨ 核心功能

### 🧠 认知缺口发现
- **三层认知模型**：Unknown Unknowns / Known Unknowns / Unknown Knowns
- **智能追问系统**：基于当前认知水平提出边界问题
- **认知雷达扫描**：可视化展示知识图谱中的盲点

### 🌳 卡片式思维导图
- **认知卡片**：问题、答案、概念、示例四种类型
- **主分支系统**：核心思考路径记录
- **追问分支**：临时深入探索，不影响主线程
- **反向映射**：答案→问题的双向验证

### 🔄 双向学习模式
- **学习模式**：探索未知，发现新问题
- **复盘模式**：巩固已知，验证理解深度
- **社区模式**：专家经验共享，思维模板复用

### 🏆 权威性透明化
- **经验背景标注**：明确建议来源和背景
- **专家认证系统**：领域专家贡献高质量内容
- **可信度评估**：多维度评估建议的可信度

## 🏗️ 技术架构

### 后端技术栈
- **框架**：Spring Boot 3.2.5 + Java 17
- **数据库**：PostgreSQL 16 (主业务) + Neo4j 5 (知识图谱)
- **缓存**：Redis 7 (会话/热点数据)
- **搜索**：Elasticsearch 8 (全文检索)
- **API文档**：SpringDoc OpenAPI 3.0
- **安全**：JWT认证 + Spring Security

### 前端技术栈
- **框架**：React 18 + TypeScript 5
- **状态管理**：Zustand 4
- **UI组件**：Ant Design 5
- **可视化**：D3.js + React Flow
- **构建工具**：Vite 5

### 基础设施
- **容器化**：Docker + Docker Compose
- **部署**：Kubernetes (规划中)
- **监控**：Prometheus + Grafana (规划中)
- **CI/CD**：GitHub Actions (规划中)

## 📁 项目结构

```
cogninav/
├── backend/                    # 后端服务
│   └── cogninav-api/          # Spring Boot API服务
├── frontend/                  # 前端应用
│   └── cogninav-web/          # React前端应用
├── infrastructure/            # 基础设施
│   └── docker/               # Docker配置
├── docs/                     # 项目文档
└── README.md                 # 项目总览
```

## 🚀 快速开始

### 环境要求
- Java 17+
- Node.js 20+
- Docker & Docker Compose
- Maven 3.9+

### 1. 启动基础设施
```bash
cd infrastructure/docker
docker-compose up -d
```

### 2. 启动后端服务
```bash
cd backend/cogninav-api
./mvnw spring-boot:run
```

### 3. 启动前端服务
```bash
cd frontend/cogninav-web
npm install
npm run dev
```

### 4. 访问应用
- **前端应用**：http://localhost:3000
- **后端API**：http://localhost:8080/api
- **API文档**：http://localhost:8080/swagger-ui.html
- **数据库管理**：
  - PostgreSQL: http://localhost:5050 (admin/admin123)
  - Redis: http://localhost:8081
  - Neo4j: http://localhost:7474 (neo4j/cogninav123)

## 📊 数据模型

### 核心实体
1. **User** - 用户（专家/学习者）
2. **CognitiveCard** - 认知卡片（问题/答案/概念/示例）
3. **CardRelationship** - 卡片关系（8种关系类型）
4. **LearningPath** - 学习路径
5. **LearningSession** - 学习会话

### 关系类型
- `ANSWER_TO` - 答案对应
- `QUESTION_FROM` - 问题来源
- `BRANCH_FROM` - 分支来源
- `RELATED_TO` - 相关关系
- `PREREQUISITE` - 先决条件
- `SIMILAR_TO` - 相似关系
- `CONTRAST_WITH` - 对比关系
- `EXAMPLE_OF` - 示例关系

## 🎨 设计理念

### 用户体验设计
- **渐进式学习**：从简单到复杂，逐步深入
- **即时反馈**：学习过程中的实时指导
- **个性化推荐**：基于学习历史的智能推荐
- **可视化展示**：复杂的认知关系直观呈现

### 产品哲学
1. **认知民主化**：降低高级思维获取门槛
2. **过程显性化**：让思考过程变得可见
3. **经验可移植**：封装专家思维为可复用模板
4. **社区驱动**：用户贡献内容，系统持续进化

## 📈 项目路线图

### 阶段一：MVP (1-3个月)
- ✅ 项目规划与设计
- ✅ 技术选型与环境搭建
- 🔄 后端API开发
- ⏳ 前端界面开发
- ⏳ 基础AI集成

### 阶段二：功能完善 (4-6个月)
- ⏳ 完整学习系统
- ⏳ 社区功能
- ⏳ 移动端适配
- ⏳ 性能优化

### 阶段三：商业化 (7-12个月)
- ⏳ 付费订阅系统
- ⏳ 企业版功能
- ⏳ 数据分析平台
- ⏳ API开放平台

## 🤝 贡献指南

我们欢迎各种形式的贡献！请查看 [CONTRIBUTING.md](docs/CONTRIBUTING.md) 了解详情。

### 开发流程
1. Fork项目
2. 创建功能分支 (`git checkout -b feature/amazing-feature`)
3. 提交更改 (`git commit -m 'Add some amazing feature'`)
4. 推送到分支 (`git push origin feature/amazing-feature`)
5. 创建Pull Request

### 代码规范
- 后端：遵循Google Java Style Guide
- 前端：使用ESLint + Prettier
- 提交信息：使用Conventional Commits规范

## 📄 许可证

本项目采用 MIT 许可证 - 查看 [LICENSE](LICENSE) 文件了解详情。

## 📞 联系方式

- **项目负责人**：轩 (Daniel Zheng)
- **技术架构**：十五 (Fifteen)
- **项目状态**：开发中
- **创建时间**：2026-03-01

## 🙏 致谢

感谢所有为这个项目做出贡献的人！特别感谢：
- **陈果老师** - 《好的孤独》启发了项目的哲学思考
- **认知科学研究者** - 为项目提供了理论基础
- **开源社区** - 提供了优秀的技术工具和框架

---

*"认知的边界不是终点，而是新的起点。"*