package main.processing.commands.concrete;

import fileio.CommandInput;
import main.entities.Workflow;
import main.entities.tickets.Ticket;
import main.enums.Role;
import main.processing.commands.Command;
import main.processing.io.OutputHandler;

import java.util.Comparator;
import java.util.List;

public class ViewAssignedTicketsCommand extends Command {
    private final OutputHandler outputHandler;
    public ViewAssignedTicketsCommand(CommandInput commandInput, Workflow workflow,
                                      OutputHandler outputHandler) {
        List<Role> roles = List.of(Role.DEVELOPER);
        super(commandInput, workflow, roles);
        this.outputHandler = outputHandler;
    }

    @Override
    public void execute() {
        CommandInput commandInput = getCommandInput();
        Workflow workflow = getWorkflow();

        List<Ticket> ticketsToView = workflow.getTickets().stream()
                .filter(t -> commandInput.getUsername().equals(t.getAssignedTo()))
                .sorted(Comparator.comparing(Ticket::getBusinessPriority, Comparator.reverseOrder())
                        .thenComparing(Ticket::getCreatedAt)
                        .thenComparingInt(Ticket::getId))
                .toList();

        outputHandler.viewAssignedTicketsOutput(ticketsToView);
    }
}
