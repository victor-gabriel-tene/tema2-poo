package main.entities.users;

import lombok.Getter;
import main.enums.Role;

@Getter
public abstract class User {
    private String username;
    private String email;
    private Role role;

    public User(String username, String email, Role role) {
        this.username = username;
        this.email = email;
        this.role = role;
    }
}
