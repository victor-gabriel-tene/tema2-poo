package main.processing.commands.concrete;

import fileio.CommandInput;
import main.entities.Workflow;
import main.entities.milestones.Milestone;
import main.entities.tickets.Ticket;
import main.entities.users.User;
import main.enums.Role;
import main.enums.TicketStatus;
import main.processing.commands.Command;
import main.processing.exceptions.InexistentUserException;
import main.processing.io.OutputHandler;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Designs the viewTickets command.
 * Used to implement the COMMAND design pattern.
 */
public class ViewTicketsCommand extends Command {
    private final OutputHandler outputHandler;

    public ViewTicketsCommand(final CommandInput commandInput,
                              final Workflow workflow,
                              final OutputHandler outputHandler) {
        super(commandInput, workflow, List.of(Role.REPORTER, Role.DEVELOPER, Role.MANAGER));
        this.outputHandler = outputHandler;
    }

    /**
     * Executes the viewTickets command.
     * @throws InexistentUserException exception thrown by the current command when the author of
     *                                 the commmand is not found.
     */
    @Override
    public void execute() throws InexistentUserException {
        CommandInput commandInput = getCommandInput();
        Workflow workflow = getWorkflow();

        User user = workflow.findUser(commandInput.getUsername());

        List<Ticket> ticketsToView = new ArrayList<>(workflow.getTickets());

        switch (user.getRole()) {
            case REPORTER -> {
                ticketsToView = ticketsToView.stream()
                        .filter(ticket -> user.getUsername().equals(ticket.getReportedBy()))
                        .collect(Collectors.toCollection(ArrayList::new));
            }
            case DEVELOPER -> {
                List<Milestone> milestones = workflow.getMilestones().stream()
                        .filter(m -> m.getAssignedDevs().contains(user.getUsername()))
                        .collect(Collectors.toCollection(ArrayList::new));

                ticketsToView = new ArrayList<>();
                for (Milestone milestone : milestones) {
                    ticketsToView.addAll(milestone.getTickets().stream()
                            .filter(ticketId -> workflow.getTickets().get(ticketId)
                                    .getStatus().equals(TicketStatus.OPEN))
                            .map(ticketId -> workflow.getTickets().get(ticketId))
                            .collect(Collectors.toCollection(ArrayList::new))
                    );
                }
            }
            default -> { }
        }

        ticketsToView.sort(Comparator
                .comparing(Ticket::getCreatedAt)
                .thenComparing(Ticket::getId));

        outputHandler.viewTicketsOutput(ticketsToView);
    }
}
