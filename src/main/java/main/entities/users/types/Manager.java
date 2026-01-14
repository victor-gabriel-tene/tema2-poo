package main.entities.users.types;

import lombok.Getter;
import main.entities.users.User;
import main.enums.Role;

import java.time.LocalDate;
import java.util.List;

/**
 * Defines the manager.
 */
@Getter
public class Manager extends User {
    private final LocalDate hireDate;
    private final List<String> subordinates;

    public Manager(final String username, final String email, final Role role,
                   final LocalDate hireDate, final List<String> subordinates) {
        super(username, email, role);

        this.hireDate = hireDate;
        this.subordinates = subordinates;
    }
}
