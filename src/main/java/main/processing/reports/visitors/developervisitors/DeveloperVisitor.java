package main.processing.reports.visitors.developervisitors;

import main.entities.Workflow;
import main.entities.tickets.Ticket;
import main.entities.users.types.Developer;

import java.util.List;

public interface DeveloperVisitor {
    double visitJunior(Developer junior, List<Ticket> closedTickets);
    double visitMid(Developer mid, List<Ticket> closedTickets);
    double visitSenior(Developer senior, List<Ticket> closedTickets);
}
