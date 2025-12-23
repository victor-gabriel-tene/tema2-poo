package main.entities.users.types;

import main.enums.Expertise;
import main.enums.Seniority;
import main.entities.users.User;

public class Developer extends User {
    private String hireDate;
    private Expertise expertiseArea;
    private Seniority seniority;
}
