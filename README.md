# Database MCP

面向 AI Agent 的只读数据库元数据 MCP 服务。项目独立于 Aegis，可被 Claude Code、其他 MCP Client 或业务 Agent 复用。

## 当前阶段

本仓库先建立工程骨架、架构边界与安全基线。首期聚焦**数据库结构元数据查询**，不提供任意 SQL 执行能力。

## 支持的数据源

- Oracle
- PostgreSQL
- GaussDB
- OceanBase
- GoldenDB

数据库类型并不等于同时连接所有数据源：服务只连接部署配置中明确启用、且当前运行环境可达的数据源。生产环境建议按安全域部署独立实例。

## 技术基线

- Java 17
- Maven 多模块
- 官方 MCP Java SDK
- JDBC / JDBC DatabaseMetaData
- 统一元数据模型 + 数据库方言扩展

SDK 版本在实现阶段应与官方 Java SDK 发布版本对齐；不得使用 SNAPSHOT 作为生产依赖。

## 工程模块

- `database-mcp-core`：统一元数据模型、数据源抽象、适配器接口和安全边界。
- `database-mcp-server`：MCP Server、工具注册、配置装配与运行入口。
- `docs/`：架构、工具契约、安全及实施计划。
- `config/`：不含真实凭据的配置模板。

## 安全原则

1. 仅开放元数据读取工具，不开放任意 SQL 工具。
2. 数据库账号使用最小权限，只授予读取数据字典/系统目录所需权限。
3. 数据源白名单由部署配置控制，调用方不能提交 JDBC URL 或凭据。
4. 凭据从环境变量或外部密钥系统注入，不进入 Git。
5. 默认不读取业务表行数据，不执行 DDL、DML、存储过程或管理操作。
6. 查询结果、日志和异常不得泄露密码、连接串中的秘密或业务数据。

## 快速开始

当前仓库处于骨架阶段，尚未提供可运行的数据库连接器。请先阅读：

- [架构说明](docs/architecture.md)
- [工具契约](docs/mcp-tools.md)
- [安全基线](docs/security.md)
- [实施路线](docs/roadmap.md)

## License

待项目所有者确认后补充。
