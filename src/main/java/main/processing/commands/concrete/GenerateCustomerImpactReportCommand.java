package main.processing.commands.concrete;

import fileio.CommandInput;
import main.entities.Workflow;
import main.enums.ReportType;
import main.enums.Role;
import main.processing.commands.Command;
import main.processing.io.OutputHandler;
import main.processing.reports.TicketsReport;
import main.processing.reports.visitors.ticketvisitors.concrete.CustomerImpactVisitor;

import java.util.List;

public class GenerateCustomerImpactReportCommand extends Command {
    private final OutputHandler outputHandler;

    public GenerateCustomerImpactReportCommand(CommandInput commandInput, Workflow workflow,
                                               OutputHandler outputHandler) {
        List<Role> roles = List.of(Role.MANAGER);
        super(commandInput, workflow, roles);
        this.outputHandler = outputHandler;
    }

    @Override
    public void execute() {
        Workflow workflow = getWorkflow();

        CustomerImpactVisitor visitor = new CustomerImpactVisitor();
        TicketsReport customerReport = new TicketsReport(workflow, visitor, ReportType.CUSTOMER_IMPACT);

        outputHandler.reportOutput(customerReport);
    }
}
