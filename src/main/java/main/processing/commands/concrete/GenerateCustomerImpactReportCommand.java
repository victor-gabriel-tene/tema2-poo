package main.processing.commands.concrete;

import fileio.CommandInput;
import main.entities.Workflow;
import main.enums.ReportType;
import main.enums.Role;
import main.processing.commands.Command;
import main.processing.io.OutputHandler;
import main.processing.reports.Report;
import main.processing.reports.visitors.concrete.CustomerImpactVisitor;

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
        Report customerReport = new Report(workflow, visitor);

        outputHandler.reportOutput(customerReport, ReportType.CUSTOMER_IMPACT);
    }
}
