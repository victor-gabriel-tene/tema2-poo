package main.processing.commands.concrete;

import fileio.CommandInput;
import main.entities.Workflow;
import main.entities.milestones.Milestone;
import main.entities.milestones.Repartition;
import main.entities.tickets.Action;
import main.entities.tickets.Ticket;
import main.enums.Role;
import main.enums.TicketStatus;
import main.processing.commands.Command;
import main.processing.exceptions.BaseException;
import main.processing.exceptions.InProgressTicketAssignationException;

import java.util.Comparator;
import java.util.List;

public class UndoAssignTicketCommand extends Command {
    public UndoAssignTicketCommand(CommandInput commandInput, Workflow workflow) {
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

        if (!ticket.getStatus().equals(TicketStatus.IN_PROGRESS)) {
            throw new InProgressTicketAssignationException(
                    "Only IN_PROGRESS tickets can be unassigned."
            );
        }

        ticket.setStatus(TicketStatus.OPEN);
        ticket.setAssignedAt(null);
        ticket.setAssignedTo(null);
        ticket.getActions().add(
                Action.builder()
                        .action("DE-ASSIGNED")
                        .by(commandInput.getUsername())
                        .timestamp(commandInput.getTimestamp())
                        .build()
        );
        ticket.getActions().add(
                Action.builder()
                        .action("STATUS_CHANGED")
                        .fromStatus(TicketStatus.IN_PROGRESS)
                        .toStatus(TicketStatus.OPEN)
                        .by(commandInput.getUsername())
                        .timestamp(commandInput.getTimestamp())
                        .build()
        );

        Milestone milestone = workflow.getMilestones().stream()
                .filter(m -> m.getTickets().contains(commandInput.getTicketID()))
                .findFirst().orElse(null);
        if (milestone == null) { return; }

        Repartition currentRepartition = milestone.getRepartition().stream()
                .filter(rep -> rep.getDeveloper().equals(commandInput.getUsername()))
                .findFirst().orElse(null);
        if (currentRepartition == null) { return; }

        currentRepartition.getAssignedTickets().remove(commandInput.getTicketID());
        milestone.getRepartition().sort(Comparator
                .comparingInt((Repartition repartition) -> repartition.getAssignedTickets().size())
                .thenComparing(Repartition::getDeveloper)
        );
    }
}
