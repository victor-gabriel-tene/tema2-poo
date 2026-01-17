package main.processing.reports.visitors.developervisitors;

import main.entities.tickets.Ticket;
import main.entities.users.types.Developer;

import java.util.List;

/**
 * Defines the DeveloperVisitor, that should be able to visit junior, mid and senior developers.
 * Used to implement the VISITOR design pattern.
 */
public interface DeveloperVisitor {
    /**
     * Visits a junior developer.
     * @param junior the junior developer.
     * @param closedTickets the by the developer closed tickets list.
     * @return the performance of the developer.
     */
    double visitJunior(Developer junior, List<Ticket> closedTickets);

    /**
     * Visits a mid developer.
     * @param mid the mid developer.
     * @param closedTickets the by the developer closed tickets list.
     * @return the performance of the developer.
     */
    double visitMid(Developer mid, List<Ticket> closedTickets);

    /**
     * Visits a senior developer.
     * @param senior the senior developer.
     * @param closedTickets the by the developer closed tickets list.
     * @return the performance of the developer.
     */
    double visitSenior(Developer senior, List<Ticket> closedTickets);
}
