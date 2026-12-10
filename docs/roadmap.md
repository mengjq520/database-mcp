# 实施路线

## 阶段 0：工程基线（当前）

- [x] 创建独立仓库与 Maven 多模块骨架
- [x] 明确 MCP 与 Aegis 的职责边界
- [x] 定义首期元数据工具契约
- [x] 建立只读与数据源白名单安全基线
- [ ] 验证 MCP Java SDK 依赖版本与传输方式
- [ ] 建立 CI、格式检查和依赖漏洞扫描

## 阶段 1：核心模型与 Server

- [ ] 实现统一元数据模型
- [ ] 实现 Adapter SPI 和 DataSource Registry
- [ ] 实现 MCP Server 与工具注册
- [ ] 完成输入校验、超时、分页/截断和错误映射

## 阶段 2：数据库适配

建议先以 PostgreSQL 和 Oracle 验证通用模型，再逐个适配 GaussDB、OceanBase、GoldenDB。每个产品必须明确具体版本、兼容模式、JDBC 驱动版本和元数据能力矩阵。

- [ ] Oracle
- [ ] PostgreSQL
- [ ] GaussDB
- [ ] OceanBase
- [ ] GoldenDB

## 阶段 3：安全与质量

- [ ] 数据库最小权限脚本与权限矩阵
- [ ] Adapter 集成测试（优先 Testcontainers；厂商数据库使用专用测试环境）
- [ ] 负向安全测试
- [ ] 性能与稳定性测试
- [ ] 可观测性与审计

## 阶段 4：Aegis 接入

- [ ] 提供 MCP Client 配置样例
- [ ] 新增独立 Skill：db-schema-query
- [ ] 明确 Aegis 只消费工具，不持有数据库凭据
- [ ] 端到端验证结构查询和权限隔离
