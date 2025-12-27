package main.entities.users.types;

import main.entities.users.User;
import main.enums.Role;

public class Reporter extends User {
    public Reporter(String username, String email, Role role) {
        super(username, email, role);
    }
}
