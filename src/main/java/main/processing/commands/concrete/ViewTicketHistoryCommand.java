package main.processing.commands.concrete;

import fileio.CommandInput;
import main.entities.Workflow;
import main.entities.tickets.Action;
import main.entities.tickets.Ticket;
import main.entities.users.User;
import main.enums.Role;
import main.processing.commands.Command;
import main.processing.exceptions.BaseException;
import main.processing.io.OutputHandler;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ViewTicketHistoryCommand extends Command {
    private final OutputHandler outputHandler;

    public ViewTicketHistoryCommand(CommandInput commandInput, Workflow workflow,
                                    OutputHandler outputHandler) {
        List<Role> roles = List.of(Role.DEVELOPER, Role.MANAGER);
        super(commandInput, workflow, roles);
        this.outputHandler = outputHandler;
    }

    @Override
    public void execute() {
        CommandInput commandInput = getCommandInput();
        Workflow workflow = getWorkflow();

        User user = workflow.findUser(commandInput.getUsername());

        List<Ticket> ticketsToView = new ArrayList<>();

        // TODO: Istoricul unui tichet la care un developer a renunțat nu conține și informații ulterioare momentului comenzii undoAssignTicket.

        switch (user.getRole()) {
            case DEVELOPER -> {
                for (Ticket ticket : workflow.getTickets()) {
                    ticket.getActions().stream()
                            .filter(action -> action.getAction().equals("ASSIGNED") &&
                                    action.getBy().equals(user.getUsername()))
                            .findFirst().ifPresent(_ -> ticketsToView.add(ticket));
                }
            }

            case MANAGER -> {
                for (Ticket ticket : workflow.getTickets()) {
                    ticket.getActions().stream()
                            .filter(action -> action.getAction().equals("ADDED_TO_MILESTONE") &&
                                    action.getBy().equals(user.getUsername()))
                            .findFirst().ifPresent(_ -> ticketsToView.add(ticket));
                }
            }
        }

        ticketsToView.sort(Comparator
                .comparing(Ticket::getCreatedAt)
                .thenComparing(Ticket::getId)
        );

        outputHandler.viewTicketHistoryOutput(ticketsToView);
    }
}
