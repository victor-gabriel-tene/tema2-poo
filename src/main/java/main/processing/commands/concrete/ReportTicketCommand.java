package main.processing.commands.concrete;

import fileio.CommandInput;
import main.entities.tickets.Ticket;
import main.entities.tickets.TicketFactory;
import main.entities.tickets.factories.BugFactory;
import main.entities.tickets.factories.FeatureRequestFactory;
import main.entities.tickets.factories.UIFeedbackFactory;
import main.entities.tickets.types.Bug;
import main.entities.tickets.types.FeatureRequest;
import main.entities.tickets.types.UIFeedback;
import main.enums.Phase;
import main.enums.Role;
import main.entities.Workflow;
import main.processing.commands.Command;
import main.processing.exceptions.AnonymousReportException;
import main.processing.exceptions.BaseException;
import main.processing.exceptions.IncorrectReportPeriodException;

import java.time.LocalDate;

import java.util.List;

public class ReportTicketCommand extends Command {
    private final CommandInput commandInput;
    private final Workflow workflow;

    public ReportTicketCommand(CommandInput commandInput,  Workflow workflow) {
        this.commandInput = commandInput;
        this.workflow = workflow;

        List<Role> roles = List.of(Role.REPORTER);
        super.setAllowedRoles(roles);
    }

    @Override
    public void execute() throws BaseException {
        LocalDate now = commandInput.getTimestamp();
        if (workflow.getPhase() != Phase.TESTING) {
            throw new IncorrectReportPeriodException("Tickets can only be reported during testing phases.");
        }

        if (commandInput.getParams().getReportedBy().isEmpty()
                && !commandInput.getParams().getType().equals("BUG")) {
            throw new AnonymousReportException("Anonymous reports are only allowed for tickets of type BUG.");
        }


        Ticket newTicket = null;
        String type = commandInput.getParams().getType();

        switch (type) {
            case "BUG" -> {
                TicketFactory<Bug> bugFactory = new BugFactory(commandInput, workflow);
                newTicket = bugFactory.createTicket();
            }
            case "FEATURE_REQUEST" -> {
                TicketFactory<FeatureRequest> featureRequestFactory = new FeatureRequestFactory(commandInput, workflow);
                newTicket = featureRequestFactory.createTicket();
            }
            case "UI_FEEDBACK" -> {
                TicketFactory<UIFeedback> uiFeedbackFactory = new UIFeedbackFactory(commandInput, workflow);
                newTicket = uiFeedbackFactory.createTicket();
            }
            default -> {}
        }

        workflow.getTickets().add(newTicket);
    }
}
