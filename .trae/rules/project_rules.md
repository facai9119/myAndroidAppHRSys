# 人力资源管理系统(HRSystem) - 项目规则

## 1. 项目概述

- **项目名称**: 人力资源管理系统(HRSystem)
- **项目类型**: Android移动应用
- **主要功能**: 
  - 打卡系统: 员工签到签退、打卡记录查询
  - 待办/待阅事项: 任务管理、文档查阅跟踪

## 2. 代码风格指南

- **语言**: Java (Android)
- **缩进**: 4个空格，不使用Tab
- **行宽**: 最多120个字符
- **花括号**: 与控制语句在同一行
- **命名规范**: 
  - 类名: 大驼峰命名法 (如: MainActivity, AttendanceManager)
  - 方法名: 小驼峰命名法 (如: onCreate, checkInOut)
  - 变量名: 小驼峰命名法 (如: userName, checkInTime)
  - 常量名: 全大写，下划线分隔 (如: MAX_ATTEMPTS, DEFAULT_TIMEOUT)
- **注释**: Javadoc风格的方法注释，关键逻辑添加单行注释

## 3. 项目架构

采用MVVM (Model-View-ViewModel)架构模式：

- **Model**: 负责数据处理和业务逻辑，包括数据模型、数据库操作、网络请求等
- **View**: 负责用户界面展示，包括Activity、Fragment、XML布局等
- **ViewModel**: 连接Model和View，处理业务逻辑、状态管理和数据绑定


## 4. 功能模块划分

### 4.1 打卡系统

- **包路径**: `com.example.hrsystem.ui.attendance`
- **主要类**: 
  - `AttendanceActivity`: 打卡界面
  - `AttendanceRecordAdapter`: 打卡记录列表适配器
  - `AttendanceViewModel`: 打卡业务逻辑处理
- **数据模型**: `AttendanceRecord.java`
- **存储**: 使用Room数据库存储打卡记录

### 4.2 待办/待阅事项

- **包路径**: `com.example.hrsystem.ui.task`
- **主要类**: 
  - `TaskListActivity`: 任务列表界面
  - `TaskDetailActivity`: 任务详情界面
  - `TaskViewModel`: 任务业务逻辑处理
- **数据模型**: `TaskItem.java`
- **存储**: 使用Room数据库存储任务

## 5. AI辅助开发规范

### 5.1 代码生成规则

- 在生成新类/方法前，先使用搜索工具确认该功能是否已存在
- 生成代码时必须遵循项目的命名规范和代码风格
- 生成UI相关代码时，需遵循Material Design设计规范
- 生成数据库操作代码时，必须包含事务处理和错误捕获

### 5.2 功能实现指导

#### 5.2.1 打卡系统
- 实现GPS定位功能，记录打卡地点
- 实现人脸识别/指纹识别等生物识别功能增强安全性
- 实现异常打卡提醒和统计分析

#### 5.2.2 待办/待阅事项
- 实现任务分类（待办、进行中、已完成）
- 实现任务优先级管理
- 实现任务提醒功能
- 支持任务附件上传和查看

### 5.3 技术选型建议

- **数据库**: Room Persistence Library
- **网络请求**: Retrofit + OkHttp
- **图片加载**: Glide
- **异步处理**: Coroutines + LiveData
- **UI组件**: Jetpack Compose (如采用现代化UI设计)

## 6. 版本控制规范

- **分支策略**: 
  - `main`: 主分支，保持稳定可发布状态
  - `develop`: 开发分支，日常开发工作在此分支进行
  - `feature/xxx`: 特性分支，开发新功能时从develop分支创建
- **提交信息**: 清晰描述变更内容，格式为`[模块名] 简短描述`
- **提交频率**: 每个有意义的功能完成或bug修复后及时提交

## 7. 资源管理

- **字符串资源**: 所有字符串必须放在strings.xml文件中，支持多语言
- **颜色资源**: 定义统一的主题色和功能色，放在colors.xml
- **图标资源**: 使用Material Icons，放在drawable目录
- **布局文件**: 遵循扁平化设计原则，减少嵌套层级

## 8. 性能优化建议

- 使用RecyclerView替代ListView
- 图片加载使用缓存机制
- 数据库操作使用异步线程
- 避免内存泄漏，特别是在Activity和Fragment中
- 合理使用缓存，减少网络请求

## 9. 安全规范

- 敏感数据加密存储
- 网络请求使用HTTPS
- 合理设置权限请求
- 防止SQL注入和XSS攻击

## 10. 测试指南

- 为核心业务逻辑编写单元测试
- 为UI交互编写界面测试
- 定期进行性能测试和安全测试
- 使用Android Studio的测试工具进行自动化测试

---

请根据项目进展和团队需求，随时更新和完善这些规则。