package main.processing.reports.visitors.developervisitors;

import main.entities.Workflow;
import main.entities.tickets.Ticket;

import java.util.List;

public interface DeveloperElement {
    double accept(DeveloperVisitor visitor, List<Ticket> closedTickets);
}
