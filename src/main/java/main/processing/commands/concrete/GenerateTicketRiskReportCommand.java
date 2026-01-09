package main.processing.commands.concrete;

import fileio.CommandInput;
import main.entities.Workflow;
import main.enums.ReportType;
import main.enums.Role;
import main.processing.commands.Command;
import main.processing.io.OutputHandler;
import main.processing.reports.Report;
import main.processing.reports.visitors.concrete.TicketRiskVisitor;

import java.util.List;

public class GenerateTicketRiskReportCommand extends Command {
    private final OutputHandler outputHandler;

    public GenerateTicketRiskReportCommand(CommandInput commandInput, Workflow workflow,
                                           OutputHandler outputHandler) {
        List<Role> roles = List.of(Role.MANAGER);
        super(commandInput, workflow, roles);
        this.outputHandler = outputHandler;
    }

    @Override
    public void execute() {
        Workflow workflow = getWorkflow();

        TicketRiskVisitor visitor = new TicketRiskVisitor();
        Report ticketRiskReport = new Report(workflow, visitor, ReportType.TICKET_RISK);

        outputHandler.reportOutput(ticketRiskReport);
    }
}
