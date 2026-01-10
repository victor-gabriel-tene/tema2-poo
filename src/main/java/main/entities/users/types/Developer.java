package main.entities.users.types;

import lombok.Getter;
import lombok.Setter;
import main.entities.Workflow;
import main.entities.tickets.Ticket;
import main.enums.*;
import main.entities.users.User;
import main.processing.notifications.Subscriber;
import main.processing.reports.visitors.developervisitors.DeveloperElement;
import main.processing.reports.visitors.developervisitors.DeveloperVisitor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Getter
@Setter
public class Developer extends User implements Subscriber, DeveloperElement {
    private final LocalDate hireDate;
    private final Expertise expertiseArea;
    private final Seniority seniority;
    private Double performanceScore;
    private final List<String> notifications;

    public static final Map<Seniority, List<Priority>> priorityAccess = Map.of(
            Seniority.JUNIOR, List.of(Priority.LOW, Priority.MEDIUM),
            Seniority.MID, List.of(Priority.LOW, Priority.MEDIUM, Priority.HIGH),
            Seniority.SENIOR, List.of(Priority.values())
    );

    public static final Map<Seniority, List<TicketType>> ticketTypeAccess = Map.of(
            Seniority.JUNIOR, List.of(TicketType.BUG, TicketType.UI_FEEDBACK),
            Seniority.MID, List.of(TicketType.values()),
            Seniority.SENIOR, List.of(TicketType.values())
    );

    public static final Map<Expertise, List<Expertise>> expertiseAccess = Map.of(
            Expertise.FRONTEND, List.of(Expertise.FRONTEND, Expertise.DESIGN),
            Expertise.BACKEND, List.of(Expertise.BACKEND, Expertise.DB),
            Expertise.FULLSTACK, List.of(Expertise.FRONTEND, Expertise.BACKEND, Expertise.DEVOPS,
                    Expertise.DESIGN, Expertise.DB),
            Expertise.DEVOPS, List.of(Expertise.DEVOPS),
            Expertise.DESIGN, List.of(Expertise.DESIGN, Expertise.FRONTEND),
            Expertise.DB, List.of(Expertise.DB)
    );

    public Developer(String username, String email, Role role,
                     LocalDate hireDate, Expertise expertiseArea, Seniority seniority) {
        super(username, email, role);

        this.hireDate = hireDate;
        this.expertiseArea = expertiseArea;
        this.seniority = seniority;
        this.performanceScore = 0.0;
        this.notifications = new ArrayList<>();
    }

    @Override
    public void update(String notification) {
        this.notifications.add(notification);
    }

    @Override
    public double accept(DeveloperVisitor visitor, List<Ticket> closedTickets) {
        return switch (seniority) {
            case JUNIOR -> visitor.visitJunior(this, closedTickets);
            case MID -> visitor.visitMid(this, closedTickets);
            case SENIOR -> visitor.visitSenior(this, closedTickets);
        };
    }
}
