package main.processing.reports.visitors.ticketvisitors;

/**
 * Defines the TicketElement, that should be able to accept a visitor.
 * Used to implement the VISITOR design pattern.
 */
public interface TicketElement {
    /**
     * Accepts a visitor.
     * @param visitor the accepted visitor.
     * @return the final impact score.
     */
    double accept(TicketVisitor visitor);
}
