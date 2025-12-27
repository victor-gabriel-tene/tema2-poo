package main.entities.users.types;

import main.entities.users.User;
import main.enums.Role;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Manager extends User {
    private LocalDate hireDate;
    private List<String> subordinates;

    public Manager(String username, String email, Role role, LocalDate hireDate,
                   List<String> subordinates) {
        super(username, email, role);

        this.hireDate = hireDate;
        this.subordinates = subordinates;
    }
}
