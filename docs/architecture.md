# 架构说明

## 1. 定位

Database MCP 是独立、可复用的 MCP Server，负责将真实数据库的数据字典和系统目录转换为标准化元数据工具。Aegis 仅作为 MCP Client 接入，不承载数据库驱动、连接池或凭据。

## 2. 逻辑架构

```text
MCP Client (Claude Code / Aegis / other Agent)
                  |
          MCP protocol layer
                  |
       Metadata tool service
                  |
       DataSource registry
                  |
       Metadata adapter SPI
          /  /  |  \  \
      Oracle PostgreSQL GaussDB OceanBase GoldenDB
                  |
        Read-only catalog access
```

## 3. 组件职责

- MCP Server：协议握手、工具注册、输入校验、错误映射。
- Tool Service：将 MCP 请求转换为领域查询，不接收 JDBC URL 或凭据。
- DataSource Registry：只暴露启动配置中启用的数据源。
- Adapter SPI：屏蔽数据库元数据差异。
- Database Adapter：负责厂商目录查询、类型映射和能力差异。
- Security：数据源白名单、只读连接、超时、结果上限及审计。

## 4. 数据源选择

调用方传入已配置的数据源标识 `datasourceId`，而不是数据库地址、账号或密码。服务端验证该标识存在且启用后，才路由至对应 Adapter。

首期不自动探测网络中的数据库，也不扫描未配置数据源。运行实例只连接其安全域内实际运行且明确配置的数据源。

## 5. 部署边界

同一代码库可构建统一制品；生产环境按安全域部署独立实例，分别配置网络访问、凭据、数据源白名单和审计出口。不得通过一个跨安全域的中心实例汇聚所有生产凭据。

## 6. 统一元数据

统一模型至少覆盖 Catalog、Schema、Table、Column、PrimaryKey、ForeignKey、Index、View。厂商特有字段通过 extensions 承载，不应污染跨数据库通用字段。

## 7. 设计约束

- 不把业务数据查询伪装成元数据查询。
- 不提供任意 SQL、命令执行或数据库管理工具。
- 默认不做长期元数据缓存；后续如引入缓存，必须定义 TTL、失效策略和数据源版本信息。
- 连接池上限、查询超时和结果条数必须有硬限制。
