package main.processing.commands.concrete;

import fileio.CommandInput;
import main.entities.Workflow;
import main.entities.milestones.Milestone;
import main.entities.tickets.Action;
import main.entities.tickets.Ticket;
import main.enums.MilestoneStatus;
import main.enums.Priority;
import main.enums.Role;
import main.enums.TicketStatus;
import main.processing.Utils;
import main.processing.commands.Command;
import main.processing.exceptions.BaseException;
import main.processing.exceptions.UnassignedTicketException;

import java.util.List;

public class ChangeStatusCommand extends Command {
    public ChangeStatusCommand(CommandInput commandInput, Workflow workflow) {
        List<Role> roles = List.of(Role.DEVELOPER);
        super(commandInput, workflow, roles);
    }

    @Override
    public void execute() throws BaseException {
        CommandInput commandInput = getCommandInput();
        Workflow workflow = getWorkflow();

        Ticket ticket = workflow.getTickets().stream()
                .filter(t -> t.getId().equals(commandInput.getTicketID()))
                .findFirst().orElse(null);
        if (ticket == null) { return; }

        if (!commandInput.getUsername().equals(ticket.getAssignedTo())) {
            throw new UnassignedTicketException(
                    "Ticket " + ticket.getId() +
                            " is not assigned to developer " + commandInput.getUsername() + "."
            );
        }
        if (ticket.getStatus() == TicketStatus.CLOSED) { return; }

        TicketStatus oldStatus = ticket.getStatus();
        ticket.setStatus(TicketStatus.values()[ticket.getStatus().ordinal() + 1]);
        if (ticket.getActions().isEmpty() ||
                !ticket.getActions().getLast().getAction().equals("DE-ASSIGNED")) {
            ticket.getActions().add(
                    Action.builder()
                            .action("STATUS_CHANGED")
                            .fromStatus(oldStatus)
                            .toStatus(ticket.getStatus())
                            .by(commandInput.getUsername())
                            .timestamp(commandInput.getTimestamp())
                            .build()
            );
        }

        if (ticket.getStatus() == TicketStatus.RESOLVED) {
            ticket.setSolvedAt(commandInput.getTimestamp());
        }
        if (ticket.getStatus() == TicketStatus.CLOSED) {
            Milestone milestone = workflow.getMilestones().stream()
                    .filter(m -> m.getTickets().contains(ticket.getId()))
                    .findFirst().orElse(null);
            if (milestone == null) { return; }

            milestone.getOpenTickets().remove(ticket.getId());
            milestone.getClosedTickets().add(ticket.getId());

            milestone.setCompletionPercentage(Utils.round(
                    (double) milestone.getClosedTickets().size() / milestone.getTickets().size()
            ));

            milestone.setLastClosedTicketId(ticket.getId());
        }
    }
}
