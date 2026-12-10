# ADR-0001：Database MCP 独立于 Aegis 部署

- 状态：已采纳
- 日期：2026-12-10

## 背景

Aegis 需要通过 MCP 查询真实数据库表结构，但数据库连接、驱动和凭据不应耦合到 Claude Code 项目资源目录。

## 决策

Database MCP 作为独立服务仓库和独立运行制品。Aegis 作为 MCP Client，通过项目级 MCP 配置接入服务。Aegis Skill 只负责调用策略，不负责连接数据库。

## 后果

- MCP 服务可供多个 MCP Client 复用。
- 数据库凭据和网络访问边界由服务端控制。
- Aegis 与 MCP 可独立发布。
- 需要维护独立部署、版本兼容和安全审计。
