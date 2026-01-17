package main.processing.commands.concrete;

import fileio.CommandInput;
import main.entities.Workflow;
import main.enums.ReportType;
import main.enums.Role;
import main.processing.commands.Command;
import main.processing.io.OutputHandler;
import main.processing.reports.TicketsReport;
import main.processing.reports.visitors.ticketvisitors.concrete.TicketRiskVisitor;

import java.util.List;

/**
 * Designs the generateTicketRiskReport command.
 * Used to implement the COMMAND design pattern.
 */
public class GenerateTicketRiskReportCommand extends Command {
    private final OutputHandler outputHandler;

    public GenerateTicketRiskReportCommand(final CommandInput commandInput,
                                           final Workflow workflow,
                                           final OutputHandler outputHandler) {
        super(commandInput, workflow, List.of(Role.MANAGER));
        this.outputHandler = outputHandler;
    }

    /**
     * Executes the generateTicketRiskReport command.
     */
    @Override
    public void execute() {
        Workflow workflow = getWorkflow();

        TicketRiskVisitor visitor = new TicketRiskVisitor();
        TicketsReport ticketRiskReport = new TicketsReport(ReportType.TICKET_RISK,
                visitor, workflow);

        outputHandler.reportOutput(ticketRiskReport);
    }
}
