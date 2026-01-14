package main.processing.commands.concrete;

import fileio.CommandInput;
import main.entities.Workflow;
import main.entities.tickets.Ticket;
import main.entities.users.User;
import main.enums.Role;
import main.processing.commands.Command;
import main.processing.exceptions.InexistentUserException;
import main.processing.io.OutputHandler;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Designs the viewTicketHistory command.
 * Used to implement the COMMAND design pattern.
 */
public class ViewTicketHistoryCommand extends Command {
    private final OutputHandler outputHandler;

    public ViewTicketHistoryCommand(final CommandInput commandInput,
                                    final Workflow workflow,
                                    final OutputHandler outputHandler) {
        super(commandInput, workflow, List.of(Role.DEVELOPER, Role.MANAGER));
        this.outputHandler = outputHandler;
    }

    /**
     * Executes the viewTicketHistory command.
     * @throws InexistentUserException exception thrown by the current command when the author of
     *                                 the commmand is not found.
     */
    @Override
    public void execute() throws InexistentUserException {
        CommandInput commandInput = getCommandInput();
        Workflow workflow = getWorkflow();

        User user = workflow.findUser(commandInput.getUsername());

        List<Ticket> ticketsToView = new ArrayList<>();

        switch (user.getRole()) {
            case DEVELOPER -> {
                for (Ticket ticket : workflow.getTickets()) {
                    ticket.getActions().stream()
                            .filter(action -> action.getAction().equals("ASSIGNED")
                                    && action.getBy().equals(user.getUsername()))
                            .findFirst().ifPresent(_ -> ticketsToView.add(ticket));
                }
            }

            case MANAGER -> {
                for (Ticket ticket : workflow.getTickets()) {
                    ticket.getActions().stream()
                            .filter(action -> action.getAction().equals("ADDED_TO_MILESTONE")
                                    && action.getBy().equals(user.getUsername()))
                            .findFirst().ifPresent(_ -> ticketsToView.add(ticket));
                }
            }

            default -> { }
        }

        ticketsToView.sort(Comparator
                .comparing(Ticket::getCreatedAt)
                .thenComparing(Ticket::getId)
        );

        outputHandler.viewTicketHistoryOutput(ticketsToView);
    }
}
