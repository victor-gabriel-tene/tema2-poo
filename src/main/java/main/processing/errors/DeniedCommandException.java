package main.processing.errors;

public class DeniedCommandException extends RuntimeException {
    public DeniedCommandException(String message) {
        super(message);
    }
}
