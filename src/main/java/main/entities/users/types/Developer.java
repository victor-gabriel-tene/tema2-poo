package main.entities.users.types;

import lombok.Getter;
import main.enums.Expertise;
import main.enums.Priority;
import main.enums.Role;
import main.enums.Seniority;
import main.entities.users.User;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Getter
public class Developer extends User {
    private LocalDate hireDate;
    private Expertise expertiseArea;
    private Seniority seniority;

    public static final Map<Seniority, List<Priority>> priorityAccess = Map.of(
            Seniority.JUNIOR, List.of(Priority.LOW, Priority.MEDIUM),
            Seniority.MID, List.of(Priority.LOW, Priority.MEDIUM, Priority.HIGH),
            Seniority.SENIOR, List.of(Priority.LOW, Priority.MEDIUM, Priority.HIGH, Priority.CRITICAL)
    );

    public Developer(String username, String email, Role role,
                     LocalDate hireDate, Expertise expertiseArea, Seniority seniority) {
        super(username, email, role);

        this.hireDate = hireDate;
        this.expertiseArea = expertiseArea;
        this.seniority = seniority;
    }
}
