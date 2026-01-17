package main.entities.users;

import lombok.Getter;
import main.enums.Role;

/**
 * Defines the user.
 */
@Getter
public abstract class User {
    private final String username;
    private final String email;
    private final Role role;

    public User(final String username, final String email, final Role role) {
        this.username = username;
        this.email = email;
        this.role = role;
    }
}
