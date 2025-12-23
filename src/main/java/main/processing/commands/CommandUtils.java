package main.processing.commands;

import fileio.UserInput;
import main.processing.errors.InexistentUserException;

import java.util.List;

public class CommandUtils {
    public static

    public static UserInput findUser(List<UserInput> users, String username) throws InexistentUserException {
        if (users == null) {
            throw new InexistentUserException(username);
        }

        for (UserInput user : users) {
            if (user.getUsername().equals(username)) {
                return user;
            }
        }
        throw new InexistentUserException(username);
    }
}
