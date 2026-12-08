package com.samuel.exception;

/**
 * Thrown to indicate that invalid or out-of-range input data was supplied to
 * an operation or constructor.
 * <p>
 * Extends {@link RuntimeException} so callers do not need to declare or catch
 * it explicitly when validation fails at runtime.
 */
public class InvalidDataException extends RuntimeException {

    /**
     * Constructs a new {@code InvalidDataException} with the specified detail message.
     *
     * @param message the detail message explaining why the data is invalid
     */
    public InvalidDataException(String message) {
        super(message);
    }
}
