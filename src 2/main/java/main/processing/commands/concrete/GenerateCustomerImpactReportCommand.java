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

/**
 * Designs the generateCustomerImpactReport command.
 * Used to implement the COMMAND design pattern.
 */
public class GenerateCustomerImpactReportCommand extends Command {
    private final OutputHandler outputHandler;

    public GenerateCustomerImpactReportCommand(final CommandInput commandInput,
                                               final Workflow workflow,
                                               final OutputHandler outputHandler) {
        super(commandInput, workflow, List.of(Role.MANAGER));
        this.outputHandler = outputHandler;
    }

    /**
     * Executes the generateCustomerImpactReport command.
     */
    @Override
    public void execute() {
        Workflow workflow = getWorkflow();

        CustomerImpactVisitor visitor = new CustomerImpactVisitor();
        TicketsReport customerReport = new TicketsReport(ReportType.CUSTOMER_IMPACT,
                visitor, workflow);

        outputHandler.reportOutput(customerReport);
    }
}
