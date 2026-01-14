package main.processing.exceptions;

public class InexistentUserException extends BaseException {
    public InexistentUserException(final String message) {
        super(message);
    }
}
