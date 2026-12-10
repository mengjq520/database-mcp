package io.github.mengjq520.databasemcp.core.model;

/** Supported database families. Exact product/version compatibility is adapter-specific. */
public enum DatabaseType {
    ORACLE,
    POSTGRESQL,
    GAUSSDB,
    OCEANBASE,
    GOLDENDB
}
