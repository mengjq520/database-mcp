package io.github.mengjq520.databasemcp.core.exception;

/** Sanitized domain exception; callers should not expose JDBC URLs or credentials. */
public class MetadataAccessException extends RuntimeException {

    public MetadataAccessException(String message) {
        super(message);
    }

    public MetadataAccessException(String message, Throwable cause) {
        super(message, cause);
    }
}
