# 前后端分开发计划 (Frontend + Backend split)

- 目标：将前端与后端分离为两个独立的模块/仓库，以实现更清晰的职责划分和独立部署。 
- 方案 A（推荐）：两个独立仓库 - backend 与 frontend，接口契约通过文档和自动化测试保持一致。
- 方案 B：在同一个仓库中保留 backend/ 与 frontend/ 两个子模块，便于单仓库协作，但需要明确构建与部署脚本。

## 实现步骤（推荐方案 A）
- 1) 创建两个独立仓库：
  - yourorg-backend（后端代码）
  - yourorg-frontend（前端代码）
- 2) 将现有代码分流：
  - 后端代码移动到 backend/：包括 src/main/java、src/main/resources、pom.xml（如存在）
  - 前端代码移动到 frontend/：将 frontend/hjzdm-frontend 的内容转移到 frontend/ 下的一个统一入口，例如 frontend/hjzdm-frontend/；或者直接将整个前端仓库迁移为前端仓库的根结构
- 3) 更新构建脚本
  - 后端：独立的 Maven/Gradle 配置（pom.xml/parent pom 及 module 配置）
  - 前端：独立的 npm/yarn/pnpm 配置，代理地址、环境变量、构建产物输出路径单独配置
- 4) 统一接口契约
  - 撰写 OpenAPI 或简单的接口契约文档，确保前后端字段名、返回结构、错误码等一致
- 5) CI/CD 配置
  - 为两个仓库建立各自的流水线，确保构建、测试、打包、部署互不干扰

## 注意事项
- 变更涉及大量路径引用，请在分支中逐步执行并更新所有引用路径（如代理、Base URL、API 路径等）
- 迁移完成后执行端到端测试，确保接口契约没有破坏
- 设计阶段要保留一个回滚计划，以应对不可预期的拆分风险

## 现实落地工具/脚本
- 脚本：scripts/split_frontend_backend.sh，演示如何把现有代码分拆到 backend/ 与 frontend/ 目录（请在执行前确认当前结构）
- Patch：我可以为你生成完整的 git patch，直接应用到目标分支，包含移动、README、以及 CI 配置示例

如需，我也可以直接创建两个新仓库的初始结构与示例 PR/提交信息，帮助你快速落地。
