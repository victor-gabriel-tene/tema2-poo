package main.processing.commands.concrete;

import fileio.CommandInput;
import main.entities.tickets.factory.concretefactories.BugFactory;
import main.entities.tickets.factory.concretefactories.FeatureRequestFactory;
import main.entities.tickets.factory.concretefactories.UIFeedbackFactory;
import main.entities.tickets.types.Bug;
import main.entities.tickets.types.FeatureRequest;
import main.entities.tickets.types.UIFeedback;
import main.enums.Phase;
import main.enums.Role;
import main.entities.Workflow;
import main.enums.TicketType;
import main.processing.commands.Command;
import main.processing.exceptions.AnonymousReportException;
import main.processing.exceptions.BaseException;
import main.processing.exceptions.IncorrectReportPeriodException;

import java.util.List;

/**
 * Designs the reportTicket command.
 * Used to implement the COMMAND design pattern.
 */
public class ReportTicketCommand extends Command {
    public ReportTicketCommand(final CommandInput commandInput, final Workflow workflow) {
        super(commandInput, workflow, List.of(Role.REPORTER));
    }

    /**
     * Executes the reportTicket command.
     * @throws BaseException exception thrown by the current command.
     */
    @Override
    public void execute() throws BaseException {
        CommandInput commandInput = getCommandInput();
        Workflow workflow = getWorkflow();

        if (workflow.getPhase() != Phase.TESTING) {
            throw new IncorrectReportPeriodException(
                    "Tickets can only be reported during testing phases."
            );
        }

        if (commandInput.getParams().getReportedBy().isEmpty()
                && !commandInput.getParams().getType().equals(TicketType.BUG)) {
            throw new AnonymousReportException(
                    "Anonymous reports are only allowed for tickets of type BUG."
            );
        }

        TicketType type = commandInput.getParams().getType();
        switch (type) {
            case BUG -> {
                Bug newBug = new BugFactory(commandInput, workflow).createTicket();
                workflow.getTickets().add(newBug);
                workflow.getBugs().add(newBug);
            }
            case FEATURE_REQUEST -> {
                FeatureRequest featureRequest = new FeatureRequestFactory(commandInput, workflow)
                        .createTicket();
                workflow.getTickets().add(featureRequest);
                workflow.getFeatureRequests().add(featureRequest);
            }
            case UI_FEEDBACK -> {
                UIFeedback uiFeedback = new UIFeedbackFactory(commandInput, workflow)
                        .createTicket();
                workflow.getTickets().add(uiFeedback);
                workflow.getUiFeedbacks().add(uiFeedback);
            }
            default -> { }
        }
    }
}
