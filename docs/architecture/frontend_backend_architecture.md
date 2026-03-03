# 前端与后端架构概览

- 前端：React + CRA 开发，使用 setupProxy.js 将 API 请求代理到本地后端（9090）以实现开发环境的快速联调。
- 后端：Spring Boot 应用，提供 User、Goods、Disclosure、Category、Notification、Comment 等资源的 RESTful API。
- 数据存储：TiDB（MySQL 兼容），通过 Mapper/Service 层与业务模型交互。
- API 客户端：frontend/src/services/api.ts，统一处理 API 请求与 JWT Token 传递。
- 安全：通过 JWT（User 维度）授权访问受保护资源，前端将 token 存储在 localStorage，后端通过拦截器/过滤器进行校验（若已实现 JwtTokenUserInterceptor、JwtUtil 等）。

核心交互流程示例:
- 登录：前端 LoginPage 调用 /user/login，后端返回 token，前端缓存并跳转到首页。
- 商品搜索：前端调用 /goods/search，后端基于查询参数返回商品列表。
- 报料投稿：管理员页面提交/disclosure/add，后端写入数据库并发送通知给管理员。

变更建议：
- 为正式环境增加 API 基地址配置，区分开发/测试/生产环境。
- 将 token 的生命周期、刷新策略等做成可配置项，以提升安全性。
