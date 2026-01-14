package main.entities.users.types;

import lombok.Getter;
import lombok.Setter;
import main.entities.tickets.Ticket;
import main.entities.users.User;
import main.processing.notifications.Subscriber;
import main.processing.reports.visitors.developervisitors.DeveloperElement;
import main.processing.reports.visitors.developervisitors.DeveloperVisitor;
import main.enums.Expertise;
import main.enums.Role;
import main.enums.Seniority;
import main.enums.Priority;
import main.enums.TicketType;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Defines the developer.
 */
@Getter
@Setter
public class Developer extends User implements Subscriber, DeveloperElement {
    private final LocalDate hireDate;
    private final Expertise expertiseArea;
    private final Seniority seniority;
    private Double performanceScore;
    private final List<String> notifications;

    public static final Map<Seniority, List<Priority>> PRIORITY_ACCESS = Map.of(
            Seniority.JUNIOR, List.of(Priority.LOW, Priority.MEDIUM),
            Seniority.MID, List.of(Priority.LOW, Priority.MEDIUM, Priority.HIGH),
            Seniority.SENIOR, List.of(Priority.values())
    );

    public static final Map<Seniority, List<TicketType>> TICKET_TYPE_ACCESS = Map.of(
            Seniority.JUNIOR, List.of(TicketType.BUG, TicketType.UI_FEEDBACK),
            Seniority.MID, List.of(TicketType.values()),
            Seniority.SENIOR, List.of(TicketType.values())
    );

    public static final Map<Expertise, List<Expertise>> EXPERTISE_ACCESS = Map.of(
            Expertise.FRONTEND, List.of(Expertise.FRONTEND, Expertise.DESIGN),
            Expertise.BACKEND, List.of(Expertise.BACKEND, Expertise.DB),
            Expertise.FULLSTACK, List.of(Expertise.FRONTEND, Expertise.BACKEND, Expertise.DEVOPS,
                    Expertise.DESIGN, Expertise.DB),
            Expertise.DEVOPS, List.of(Expertise.DEVOPS),
            Expertise.DESIGN, List.of(Expertise.DESIGN, Expertise.FRONTEND),
            Expertise.DB, List.of(Expertise.DB)
    );

    public Developer(final String username, final String email, final Role role,
                     final LocalDate hireDate, final Expertise expertiseArea,
                     final Seniority seniority) {
        super(username, email, role);

        this.hireDate = hireDate;
        this.expertiseArea = expertiseArea;
        this.seniority = seniority;
        this.performanceScore = 0.0;
        this.notifications = new ArrayList<>();
    }

    /**
     * Receives the given notification and adds it to a list.
     * @param notification the received notification.
     */
    @Override
    public void update(final String notification) {
        this.notifications.add(notification);
    }

    /**
     * Accepts a visitor and receives the by the developer closed tickets list.
     * @param visitor the accepted visitor.
     * @param closedTickets the by the developer closed tickets list
     * @return the performance of the developer.
     */
    @Override
    public double accept(final DeveloperVisitor visitor, final List<Ticket> closedTickets) {
        return switch (seniority) {
            case JUNIOR -> visitor.visitJunior(this, closedTickets);
            case MID -> visitor.visitMid(this, closedTickets);
            case SENIOR -> visitor.visitSenior(this, closedTickets);
        };
    }
}
