# MCP 工具契约（首期）

工具输入输出应保持稳定、可审计、跨数据库一致。以下为目标契约，尚未注册为可运行工具。

## 1. list_datasources

列出当前实例允许使用的数据源。

输入：无。

输出：`id`、`type`、`displayName`、`enabled`。不得返回 JDBC URL、用户名、密码或内部网络拓扑。

## 2. list_schemas

列出指定数据源可见的 Schema。

输入：
- `datasourceId`：必填，服务端配置的数据源标识。
- `catalog`：可选。

输出：Schema 名称及必要的目录信息。

## 3. list_tables

列出 Schema 下的表和视图。

输入：
- `datasourceId`：必填。
- `schema`：必填。
- `namePattern`：可选，受控名称过滤。
- `objectType`：TABLE / VIEW / ALL。
- `limit`：服务端强制设置上限。

## 4. describe_table

查询单表结构。

输入：
- `datasourceId`：必填。
- `schema`：必填。
- `table`：必填。

输出：列名、数据类型、长度/精度/小数位、是否可空、默认值（按安全策略脱敏）、主键、索引、注释。不得返回表行数据。

## 5. get_table_relationships

查询外键关系。

输入：`datasourceId`、`schema`、`table`。

输出：外键名称、源列、目标 Schema/Table/Column。对未声明外键的逻辑关系不做推断。

## 6. get_database_info

返回数据库产品名、版本、驱动信息（必要时脱敏）及 Adapter 能力状态。

## 通用约束

- 所有工具必须校验 datasourceId、对象名称和权限范围。
- 不允许调用方传入 SQL、JDBC URL、连接凭据或驱动类名。
- 输出必须包含 datasourceId、databaseType、查询时间和必要的截断标识。
- 错误信息不得包含密码、完整连接串或堆栈。
- 结果数量由服务端配置硬限制，不能由调用方突破。
