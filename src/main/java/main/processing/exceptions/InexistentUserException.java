package main.processing.exceptions;

public class InexistentUserException extends RuntimeException {
    public InexistentUserException(String username) {
        super("The user " + username + " does not exist.");
    }
}
