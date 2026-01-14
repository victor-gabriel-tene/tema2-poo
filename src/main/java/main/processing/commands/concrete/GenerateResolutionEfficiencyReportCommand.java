package main.processing.commands.concrete;

import fileio.CommandInput;
import main.entities.Workflow;
import main.enums.ReportType;
import main.enums.Role;
import main.processing.commands.Command;
import main.processing.io.OutputHandler;
import main.processing.reports.TicketsReport;
import main.processing.reports.visitors.ticketvisitors.concrete.ResolutionEfficiencyVisitor;

import java.util.List;

/**
 * Designs the generateResolutionEfficiencyReport command.
 * Used to implement the COMMAND design pattern.
 */
public class GenerateResolutionEfficiencyReportCommand extends Command {
    private final OutputHandler outputHandler;

    public GenerateResolutionEfficiencyReportCommand(final CommandInput commandInput,
                                                     final Workflow workflow,
                                                     final OutputHandler outputHandler) {
        super(commandInput, workflow, List.of(Role.MANAGER));
        this.outputHandler = outputHandler;
    }

    /**
     * Executes the generateResolutionEfficiencyReport command.
     */
    @Override
    public void execute() {
        Workflow workflow = getWorkflow();

        ResolutionEfficiencyVisitor visitor = new ResolutionEfficiencyVisitor();
        TicketsReport resolutionEfficiencyReport =
                new TicketsReport(ReportType.RESOLUTION_EFFICIENCY, visitor, workflow);

        outputHandler.reportOutput(resolutionEfficiencyReport);
    }
}
