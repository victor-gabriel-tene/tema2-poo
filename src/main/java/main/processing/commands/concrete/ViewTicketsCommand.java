package main.processing.commands.concrete;

import fileio.CommandInput;
import main.entities.Workflow;
import main.entities.tickets.Ticket;
import main.entities.users.User;
import main.enums.Role;
import main.processing.commands.Command;
import main.processing.exceptions.BaseException;
import main.processing.io.OutputHandler;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ViewTicketsCommand extends Command {
    private final OutputHandler outputHandler;

    public ViewTicketsCommand(CommandInput commandInput,  Workflow workflow, OutputHandler outputHandler) {
        List<Role> roles = List.of(Role.REPORTER, Role.DEVELOPER, Role.MANAGER);
        super(commandInput, workflow, roles);
        this.outputHandler = outputHandler;
    }

    @Override
    public void execute() {
        CommandInput commandInput = getCommandInput();
        Workflow workflow = getWorkflow();

        User user = workflow.findUser(commandInput.getUsername());

        ArrayList<Ticket> ticketsToView = new ArrayList<>(workflow.getTickets());
        ticketsToView.sort(Comparator.comparing(Ticket::getCreatedAt).thenComparing(Ticket::getId));

        switch (user.getRole()) {
            case MANAGER -> {
                outputHandler.viewTicketsOutput(ticketsToView);
            }
            case REPORTER -> {
                outputHandler.viewTicketsOutput(ticketsToView.stream()
                        .filter((ticket) -> user.getUsername().equals(ticket.getReportedBy()))
                        .toList()
                );
            }
            case DEVELOPER -> {

            }
        }
    }
}
