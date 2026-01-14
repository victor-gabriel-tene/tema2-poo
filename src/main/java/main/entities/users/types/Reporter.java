package main.entities.users.types;

import main.entities.users.User;
import main.enums.Role;

/**
 * Defines the reporter.
 */
public class Reporter extends User {
    public Reporter(final String username, final String email, final Role role) {
        super(username, email, role);
    }
}
