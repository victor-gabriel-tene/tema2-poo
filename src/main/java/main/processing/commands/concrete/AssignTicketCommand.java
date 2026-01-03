package main.processing.commands.concrete;

import fileio.CommandInput;
import main.entities.Workflow;
import main.entities.milestones.Milestone;
import main.entities.milestones.Repartition;
import main.entities.tickets.Ticket;
import main.enums.Role;
import main.enums.TicketStatus;
import main.processing.commands.Command;
import main.processing.exceptions.BaseException;

import java.util.List;

public class AssignTicketCommand extends Command {
    public AssignTicketCommand(CommandInput commandInput, Workflow workflow) {
        List<Role> roles = List.of(Role.DEVELOPER);
        super(commandInput, workflow, roles);
    }

    @Override
    public void execute() throws BaseException {
        CommandInput commandInput = getCommandInput();
        Workflow workflow = getWorkflow();

        // TODO: Error handling

        Ticket ticket = workflow.getTickets().stream()
                .filter(t -> t.getId().equals(commandInput.getTicketID()))
                .findFirst().orElse(null);

        if (ticket == null) {
            return;
        }

        ticket.setStatus(TicketStatus.IN_PROGRESS);
        ticket.setAssignedAt(commandInput.getTimestamp());
        ticket.setAssignedTo(commandInput.getUsername());

        Milestone milestone = workflow.getMilestones().stream()
                .filter(m -> m.getTickets().contains(commandInput.getTicketID()))
                .findFirst().orElse(null);

        if (milestone == null) {
            return;
        }

        milestone.getOpenTickets().remove(commandInput.getTicketID());

        Repartition currentRepartition = milestone.getRepartition().stream()
                .filter(rep -> rep.getDeveloper().equals(commandInput.getUsername()))
                .findFirst().orElse(null);

        if (currentRepartition == null) {
            return;
        }

        currentRepartition.getAssignedTickets().add(commandInput.getTicketID());
    }
}
