package io.github.mengjq520.databasemcp.core.model;

import java.util.List;

/** Normalized table/view metadata. */
public record TableMetadata(
        String catalog,
        String schema,
        String name,
        String objectType,
        String comment,
        List<ColumnMetadata> columns) {

    public TableMetadata {
        columns = columns == null ? List.of() : List.copyOf(columns);
    }
}
