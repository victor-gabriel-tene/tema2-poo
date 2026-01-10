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

@Getter
public class DeveloperReport {
    private final String username;
    private final int closedTickets;
    private double averageResolutionTime;
    private final double performanceScore;
    private final Seniority seniority;

    public DeveloperReport(Developer developer, Month month, DeveloperVisitor visitor,
                           Workflow workflow) {
        this.username = developer.getUsername();

        List<Ticket> closedTickets = workflow.getTickets().stream()
                .filter(ticket -> ticket.getStatus().equals(TicketStatus.CLOSED) &&
                        ticket.getAssignedTo().equals(developer.getUsername()) &&
                        ticket.getSolvedAt().getMonth().equals(month))
                .toList();

        this.closedTickets = closedTickets.size();

        for (Ticket ticket : closedTickets) {
            this.averageResolutionTime += ChronoUnit.DAYS.between(ticket.getAssignedAt(), ticket.getSolvedAt()) + 1;
        }
        this.averageResolutionTime /= closedTickets.size();
        this.averageResolutionTime = Utils.round(averageResolutionTime);

        this.performanceScore = developer.accept(visitor, closedTickets);
        developer.setPerformanceScore(this.performanceScore);

        this.seniority = developer.getSeniority();
    }
}
