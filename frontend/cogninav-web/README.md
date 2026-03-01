# 认知导航系统 - 前端应用

## 🎯 项目简介
认知导航系统 (CogniNav) 的前端应用，帮助用户发现认知盲点、突破思维边界。

**核心理念**："一个人很难问出认知以外的问题"

## 🚀 技术栈

### 核心框架
- **React 18** - 前端框架
- **TypeScript 5** - 类型安全
- **Vite 5** - 构建工具

### UI组件
- **Ant Design 5** - 企业级UI组件库
- **React Router 6** - 路由管理
- **Zustand 4** - 状态管理
- **Axios** - HTTP客户端

### 可视化
- **D3.js** - 数据可视化
- **React Flow** - 思维导图可视化
- **Chart.js** - 图表展示

### 开发工具
- **ESLint** - 代码检查
- **Prettier** - 代码格式化
- **Husky** - Git钩子

## 📁 项目结构

```
cogninav-web/
├── src/
│   ├── api/              # API接口
│   ├── components/       # 公共组件
│   │   ├── layout/      # 布局组件
│   │   ├── common/      # 通用组件
│   │   └── cards/       # 卡片相关组件
│   ├── pages/           # 页面组件
│   │   ├── Home/        # 首页
│   │   ├── Auth/        # 认证页面
│   │   ├── Cards/       # 卡片管理
│   │   ├── Learning/    # 学习页面
│   │   └── Community/   # 社区页面
│   ├── stores/          # 状态管理
│   ├── types/           # TypeScript类型定义
│   ├── utils/           # 工具函数
│   ├── styles/          # 样式文件
│   └── App.tsx          # 根组件
├── public/              # 静态资源
└── package.json         # 依赖配置
```

## 🏃 快速开始

### 安装依赖
```bash
npm install
```

### 开发环境
```bash
npm run dev
```

### 构建生产版本
```bash
npm run build
```

### 预览构建结果
```bash
npm run preview
```

## 🔗 后端API
- **开发环境**: http://localhost:8080/api
- **生产环境**: [待配置]

## 🎨 设计规范

### 颜色主题
```css
--primary-color: #1890ff;      /* 主色 */
--success-color: #52c41a;      /* 成功色 */
--warning-color: #faad14;      /* 警告色 */
--error-color: #ff4d4f;        /* 错误色 */
--text-color: #262626;         /* 正文色 */
--text-secondary: #8c8c8c;     /* 次要文本 */
--background-color: #f5f5f5;   /* 背景色 */
```

### 响应式断点
```css
--screen-xs: 480px;    /* 超小屏幕 */
--screen-sm: 576px;    /* 小屏幕 */
--screen-md: 768px;    /* 中等屏幕 */
--screen-lg: 992px;    /* 大屏幕 */
--screen-xl: 1200px;   /* 超大屏幕 */
```

## 📱 页面规划

### 1. 首页
- 系统介绍
- 核心功能展示
- 快速开始引导

### 2. 认证页面
- 用户登录
- 用户注册
- 忘记密码

### 3. 卡片管理
- 创建/编辑卡片
- 卡片浏览
- 卡片搜索
- 标签管理

### 4. 学习页面
- 学习模式
- 复盘模式
- 学习路径
- 进度跟踪

### 5. 社区页面
- 专家模板
- 热门卡片
- 用户排行
- 经验分享

## 🔧 开发指南

### 组件开发规范
1. 使用函数组件 + Hooks
2. 组件命名使用PascalCase
3. 一个文件一个组件
4. 使用TypeScript类型定义

### 状态管理规范
1. 页面级状态使用组件state
2. 全局状态使用Zustand
3. 服务端状态使用React Query

### API调用规范
1. 使用Axios实例
2. 统一错误处理
3. 请求/响应拦截器
4. 类型安全的API定义

## 📊 项目进度

### 已完成
- ✅ 项目初始化
- ✅ 技术选型
- ✅ 基础结构搭建

### 进行中
- 🔄 基础组件开发
- 🔄 API集成
- 🔄 首页开发

### 待完成
- ⏳ 核心功能页面
- ⏳ 可视化组件
- ⏳ 移动端适配
- ⏳ 性能优化

## 🤝 贡献指南

1. Fork项目
2. 创建功能分支 (`git checkout -b feature/amazing-feature`)
3. 提交更改 (`git commit -m 'Add some amazing feature'`)
4. 推送到分支 (`git push origin feature/amazing-feature`)
5. 创建Pull Request

## 📄 许可证

MIT License

## 📞 联系方式

- **项目负责人**: 轩 (Daniel Zheng)
- **前端开发**: [你的名字]
- **GitHub**: [项目地址]

---

*最后更新: 2026-03-01*