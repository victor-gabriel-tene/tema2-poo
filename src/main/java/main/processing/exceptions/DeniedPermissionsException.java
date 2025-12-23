package main.processing.exceptions;

public class DeniedPermissionsException extends RuntimeException {
    public DeniedPermissionsException(String message) {
        super(message);
    }
}
