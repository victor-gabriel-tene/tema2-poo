package main.processing.commands.concrete;

import fileio.CommandInput;
import main.entities.Workflow;
import main.entities.milestones.Milestone;
import main.entities.tickets.Ticket;
import main.entities.users.User;
import main.enums.Role;
import main.enums.TicketStatus;
import main.processing.commands.Command;
import main.processing.io.OutputHandler;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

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
        }

        ticketsToView.sort(Comparator.comparing(Ticket::getCreatedAt).thenComparing(Ticket::getId));
        outputHandler.viewTicketsOutput(ticketsToView);
    }
}
