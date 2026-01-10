package main.processing.commands.concrete;

import fileio.CommandInput;
import main.entities.Workflow;
import main.entities.milestones.Milestone;
import main.entities.milestones.builder.MilestoneBuilder;
import main.entities.milestones.builder.MilestoneDirector;
import main.entities.tickets.Action;
import main.entities.tickets.Ticket;
import main.enums.Role;
import main.processing.commands.Command;
import main.processing.exceptions.MilestoneCreationException;

import java.util.List;

public class CreateMilestoneCommand extends Command {
    public CreateMilestoneCommand(CommandInput commandInput, Workflow workflow) {
        List<Role> roles = List.of(Role.MANAGER);
        super(commandInput, workflow, roles);
    }

    @Override
    public void execute() throws MilestoneCreationException {
        CommandInput commandInput = getCommandInput();
        Workflow workflow = getWorkflow();

        for (Integer newTicketId : commandInput.getTickets()) {
            for (Milestone milestone : workflow.getMilestones()) {
                for (Integer ticketId : milestone.getTickets()) {
                    if (ticketId.equals(newTicketId)) {
                        String errorMessage = String.format(
                                "Tickets %d already assigned to milestone %s.",
                                ticketId, milestone.getName());
                        throw new MilestoneCreationException(errorMessage);
                    }
                }
            }
        }

        MilestoneBuilder builder = new MilestoneBuilder();
        MilestoneDirector director = new MilestoneDirector(builder, workflow, commandInput);
        director.makeMilestone();
        Milestone newMilestone = builder.getMilestone();
        workflow.getMilestones().add(newMilestone);

        for (Integer ticketId : newMilestone.getTickets()) {
            Ticket ticket = workflow.getTickets().get(ticketId);
            if (ticket.getActions().isEmpty() ||
                    !ticket.getActions().getLast().getAction().equals("DE-ASSIGNED")) {
                ticket.getActions().add(
                        Action.builder()
                                .action("ADDED_TO_MILESTONE")
                                .milestone(newMilestone.getName())
                                .by(commandInput.getUsername())
                                .timestamp(commandInput.getTimestamp())
                                .build()
                );
            }
        }

        newMilestone.notifySubscribers(
                "New milestone " + newMilestone.getName() +
                        " has been created with due date " +
                        newMilestone.getDueDate().toString() + "."
        );
    }
}
