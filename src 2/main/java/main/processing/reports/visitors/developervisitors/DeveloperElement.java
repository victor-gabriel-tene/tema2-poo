package main.processing.reports.visitors.developervisitors;

import main.entities.tickets.Ticket;

import java.util.List;

/**
 * Defines the DeveloperElement, that should be able to accept a visitor.
 * Used to implement the VISITOR design pattern.
 */
public interface DeveloperElement {
    /**
     * Accepts a visitor and receives the by the developer closed tickets list.
     * @param visitor the accepted visitor.
     * @param closedTickets the by the developer closed tickets list
     * @return the performance of the developer.
     */
    double accept(DeveloperVisitor visitor, List<Ticket> closedTickets);
}
