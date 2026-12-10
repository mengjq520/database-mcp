package io.github.mengjq520.databasemcp.core.adapter;

import io.github.mengjq520.databasemcp.core.model.ColumnMetadata;
import io.github.mengjq520.databasemcp.core.model.TableMetadata;

import java.sql.SQLException;
import java.util.List;

/**
 * Database-specific metadata access contract.
 * Implementations must use catalog/metadata APIs only and must never execute caller SQL.
 */
public interface MetadataAdapter {

    String databaseProductName();

    String databaseProductVersion();

    List<String> listSchemas(String catalog) throws SQLException;

    List<String> listTables(String catalog, String schema, String namePattern,
                            boolean includeViews, int limit) throws SQLException;

    TableMetadata describeTable(String catalog, String schema, String table)
            throws SQLException;

    List<ColumnMetadata> listColumns(String catalog, String schema, String table)
            throws SQLException;
}
