package main.processing.reports;

import lombok.Getter;
import main.entities.Workflow;
import main.entities.tickets.Ticket;
import main.entities.users.types.Developer;
import main.enums.Seniority;
import main.enums.TicketStatus;
import main.processing.Utils;
import main.processing.reports.visitors.developervisitors.DeveloperVisitor;

import java.time.Month;
import java.time.temporal.ChronoUnit;
import java.util.List;

/**
 * Defines a developers' performance report.
 */
@Getter
public class DeveloperReport {
    private final String username;
    private final int closedTickets;
    private double averageResolutionTime;
    private final double performanceScore;
    private final Seniority seniority;

    /**
     * Creates the Performance report.
     * @param developer the developer whose Performance report is created.
     * @param month the month of the report.
     * @param visitor the visitor used for the creating the report.
     * @param workflow the application database.
     */
    public DeveloperReport(final Developer developer, final Month month,
                           final DeveloperVisitor visitor, final Workflow workflow) {
        this.username = developer.getUsername();

        List<Ticket> closedTicketsList = workflow.getTickets().stream()
                .filter(ticket -> ticket.getStatus().equals(TicketStatus.CLOSED)
                        && ticket.getAssignedTo().equals(developer.getUsername())
                        && ticket.getSolvedAt().getMonth().equals(month))
                .toList();

        this.closedTickets = closedTicketsList.size();

        for (Ticket ticket : closedTicketsList) {
            this.averageResolutionTime +=
                    ChronoUnit.DAYS.between(ticket.getAssignedAt(), ticket.getSolvedAt()) + 1;
        }
        this.averageResolutionTime /= closedTicketsList.size();
        this.averageResolutionTime = Utils.round(averageResolutionTime);

        this.performanceScore = developer.accept(visitor, closedTicketsList);
        developer.setPerformanceScore(this.performanceScore);

        this.seniority = developer.getSeniority();
    }
}
