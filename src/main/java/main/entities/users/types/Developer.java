package main.entities.users.types;

import main.enums.Expertise;
import main.enums.Role;
import main.enums.Seniority;
import main.entities.users.User;

import java.time.LocalDate;

public class Developer extends User {
    private LocalDate hireDate;
    private Expertise expertiseArea;
    private Seniority seniority;

    public Developer(String username, String email, Role role,
                     LocalDate hireDate, Expertise expertiseArea, Seniority seniority) {
        super(username, email, role);

        this.hireDate = hireDate;
        this.expertiseArea = expertiseArea;
        this.seniority = seniority;
    }
}
