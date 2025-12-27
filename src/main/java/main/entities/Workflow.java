package main.entities;

import fileio.UserInput;
import lombok.Getter;
import lombok.Setter;
import main.entities.tickets.Ticket;
import main.enums.Phase;
import main.enums.Role;
import main.processing.commands.Command;
import main.processing.exceptions.DeniedPermissionsException;
import main.processing.exceptions.InexistentUserException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Setter
@Getter
public class Workflow {
    private static Workflow INSTANCE = null;

    private Workflow() {}

    public static Workflow getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new Workflow();
        }
        return INSTANCE;
    }

    public static int TESTING_PHASE_DURATION = 12;

    private Phase phase;
    private LocalDate phaseStart;
    private LocalDate phaseEnd;

    private final ArrayList<Ticket> tickets = new ArrayList<>();

    public static void checkPermissions(Command command, String role) throws DeniedPermissionsException {
        if (command == null) {
            throw new DeniedPermissionsException("The command does not exist.");
        }

        List<Role> allowedRoles = command.getAllowedRoles();
        Role currentRole = Role.valueOf(role);

        if (!allowedRoles.contains(currentRole)) {
            String allowedRolesString = allowedRoles.stream()
                    .map(Role::name)
                    .collect(Collectors.joining(", "));

            String message = "The user does not have permission to execute this command: required role "
                    + allowedRolesString
                    + "; user role "
                    + role
                    + ".";
            throw new DeniedPermissionsException(message);
        }
    }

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
