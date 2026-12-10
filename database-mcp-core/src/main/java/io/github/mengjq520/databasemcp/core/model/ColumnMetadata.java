package io.github.mengjq520.databasemcp.core.model;

/** Normalized column metadata. Vendor-specific attributes belong in adapter extensions. */
public record ColumnMetadata(
        String name,
        String dataType,
        Integer size,
        Integer precision,
        Integer scale,
        boolean nullable,
        String defaultExpression,
        String comment,
        int ordinalPosition) {
}
