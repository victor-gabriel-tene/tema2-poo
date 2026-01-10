package main.processing.reports.visitors.ticketvisitors;

public interface TicketElement {
    double accept(TicketVisitor visitor);
}
