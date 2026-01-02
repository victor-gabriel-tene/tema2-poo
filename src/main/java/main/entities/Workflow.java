package main.entities;

import lombok.Getter;
import lombok.Setter;
import main.entities.milestones.Milestone;
import main.entities.tickets.Ticket;
import main.entities.tickets.types.Bug;
import main.entities.tickets.types.FeatureRequest;
import main.entities.tickets.types.UIFeedback;
import main.entities.users.User;
import main.entities.users.types.Developer;
import main.entities.users.types.Manager;
import main.entities.users.types.Reporter;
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

    private boolean stopped = false;

    private Phase phase;
    private LocalDate phaseStart;
    private LocalDate phaseEnd;

    private final ArrayList<Ticket> tickets = new ArrayList<>();
    private final ArrayList<Bug> bugs = new ArrayList<>();
    private final ArrayList<FeatureRequest> featureRequests = new ArrayList<>();
    private final ArrayList<UIFeedback> uiFeedbacks = new ArrayList<>();

    private final ArrayList<User> users = new ArrayList<>();
    private final ArrayList<Reporter> reporters = new ArrayList<>();
    private final ArrayList<Developer> developers = new ArrayList<>();
    private final ArrayList<Manager> managers = new ArrayList<>();

    private final ArrayList<Command> commands = new ArrayList<>();

    private final ArrayList<Milestone> milestones = new ArrayList<>();

    public void checkPermissions(Command command, User user) throws DeniedPermissionsException {
        List<Role> allowedRoles = command.getAllowedRoles();
        Role userRole = user.getRole();

        if (!allowedRoles.contains(userRole)) {
            String allowedRolesString = allowedRoles.stream()
                    .map(Role::name)
                    .collect(Collectors.joining(", "));

            String message = "The user does not have permission to execute this command: required role "
                    + allowedRolesString
                    + "; user role "
                    + String.valueOf(userRole)
                    + ".";
            throw new DeniedPermissionsException(message);
        }
    }

    public User findUser(String username) throws InexistentUserException {
        for (User user : users) {
            if (user.getUsername().equals(username)) {
                return user;
            }
        }
        throw new InexistentUserException(username);
    }

    public void updatePhase(LocalDate timestamp) {
        if (this.phase == Phase.TESTING && timestamp.isAfter(phaseEnd)) {
            this.phase = Phase.DEVELOPMENT;
            this.phaseStart = timestamp;
        }
    }

    public static Double round(Double n) {
        return Math.round(n * 100.0) / 100.0;
    }
}
