package main.processing.reports.visitors.developervisitors;

import main.entities.tickets.Ticket;
import main.entities.users.types.Developer;
import main.enums.Priority;
import main.enums.TicketType;
import main.processing.Utils;

import java.time.temporal.ChronoUnit;
import java.util.List;

import static java.lang.Math.max;

/**
 * Implements the PerformanceVisitor that is able to determine the performance of a developer
 * taking its seniority into consideration.
 * Used to implement the VISITOR design pattern.
 */
public class PerformanceVisitor implements DeveloperVisitor {
    /**
     * Visits a junior developer.
     * @param junior the junior developer.
     * @param closedTickets the by the developer closed tickets list.
     * @return the performance of the developer.
     */
    @Override
    public double visitJunior(final Developer junior, final List<Ticket> closedTickets) {
        int closedTicketsSize = closedTickets.size();
        if (closedTicketsSize == 0) {
            return 0;
        }

        int bugTickets = (int) closedTickets.stream()
                .filter(ticket -> ticket.getType().equals(TicketType.BUG))
                .count();
        int featureTickets = (int) closedTickets.stream()
                .filter(ticket -> ticket.getType().equals(TicketType.FEATURE_REQUEST))
                .count();
        int uiTickets = (int) closedTickets.stream()
                .filter(ticket -> ticket.getType().equals(TicketType.UI_FEEDBACK))
                .count();

        double averageResolvedTicketType = Utils.averageResolvedTicketType(bugTickets,
                featureTickets, uiTickets);
        double standardDeviation = Utils.standardDeviation(bugTickets, featureTickets, uiTickets);
        double ticketDiversityFactor = Utils.ticketDiversityFactor(bugTickets, featureTickets,
                uiTickets);
        final int seniorityBonus = 5;

        double performance = max(0, 0.5 * closedTicketsSize - ticketDiversityFactor)
                + seniorityBonus;

        return Utils.round(performance);
    }

    /**
     * Visits a mid developer.
     * @param mid the mid developer.
     * @param closedTickets the by the developer closed tickets list.
     * @return the performance of the developer.
     */
    @Override
    public double visitMid(final Developer mid, final List<Ticket> closedTickets) {
        int closedTicketsSize = closedTickets.size();
        if (closedTicketsSize == 0) {
            return 0;
        }

        int highPriorityTickets = (int) closedTickets.stream()
                .filter(ticket -> ticket.getBusinessPriority().equals(Priority.HIGH)
                        || ticket.getBusinessPriority().equals(Priority.CRITICAL))
                .count();

        double averageResolutionTime = 0.0;
        for (Ticket ticket : closedTickets) {
            averageResolutionTime += ChronoUnit.DAYS.between(ticket.getAssignedAt(),
                    ticket.getSolvedAt()) + 1;
        }
        averageResolutionTime /= closedTickets.size();

        final int seniorityBonus = 15;

        double performance = max(0, 0.5 * closedTicketsSize + 0.7 * highPriorityTickets
                - 0.3 * averageResolutionTime) + seniorityBonus;

        return Utils.round(performance);
    }

    /**
     * Visits a senior developer.
     * @param senior the senior developer.
     * @param closedTickets the by the developer closed tickets list.
     * @return the performance of the developer.
     */
    @Override
    public double visitSenior(final Developer senior, final List<Ticket> closedTickets) {
        int closedTicketsSize = closedTickets.size();
        if (closedTicketsSize == 0) {
            return 0;
        }

        int highPriorityTickets = (int) closedTickets.stream()
                .filter(ticket -> ticket.getBusinessPriority().equals(Priority.HIGH)
                        || ticket.getBusinessPriority().equals(Priority.CRITICAL))
                .count();

        double averageResolutionTime = 0.0;
        for (Ticket ticket : closedTickets) {
            averageResolutionTime += ChronoUnit.DAYS.between(ticket.getAssignedAt(),
                    ticket.getSolvedAt()) + 1;
        }
        averageResolutionTime /= closedTickets.size();

        final int seniorityBonus = 30;

        double performance = max(0, 0.5 * closedTicketsSize + 1.0 * highPriorityTickets
                - 0.5 * averageResolutionTime) + seniorityBonus;

        return Utils.round(performance);
    }
}
