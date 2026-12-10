package io.github.mengjq520.databasemcp.core.model;

import java.util.Objects;

/** Public, non-secret description of a configured data source. */
public record DataSourceDescriptor(
        String id,
        DatabaseType type,
        String displayName,
        boolean enabled) {

    public DataSourceDescriptor {
        Objects.requireNonNull(id, "id must not be null");
        Objects.requireNonNull(type, "type must not be null");
        if (id.isBlank()) {
            throw new IllegalArgumentException("id must not be blank");
        }
    }
}
