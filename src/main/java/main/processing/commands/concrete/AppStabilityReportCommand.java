package main.processing.commands.concrete;

import fileio.CommandInput;
import main.entities.Workflow;
import main.enums.AppStability;
import main.enums.ReportType;
import main.enums.Role;
import main.processing.commands.Command;
import main.processing.io.OutputHandler;
import main.processing.reports.Report;
import main.processing.reports.visitors.concrete.CustomerImpactVisitor;
import main.processing.reports.visitors.concrete.TicketRiskVisitor;

import java.util.List;

public class AppStabilityReportCommand extends Command {
    private final OutputHandler outputHandler;

    public AppStabilityReportCommand(CommandInput commandInput, Workflow workflow,
                                     OutputHandler outputHandler) {
        List<Role> roles = List.of(Role.MANAGER);
        super(commandInput, workflow, roles);
        this.outputHandler = outputHandler;
    }

    @Override
    public void execute() {
        Workflow workflow = getWorkflow();

        TicketRiskVisitor ticketRiskVisitor = new TicketRiskVisitor();
        CustomerImpactVisitor customerImpactVisitor = new CustomerImpactVisitor();

        Report ticketRiskReport = new Report(workflow, ticketRiskVisitor, ReportType.TICKET_RISK);
        Report customerImpactReport = new Report(workflow, customerImpactVisitor,
                ReportType.CUSTOMER_IMPACT);

        AppStability stability = computeStability(ticketRiskReport, customerImpactReport);
        outputHandler.appStabilityReportOutput(ticketRiskReport, customerImpactReport, stability);

        if (stability == AppStability.STABLE) {
            workflow.setStopped(true);
        }
    }

    private AppStability computeStability(Report ticketRiskReport, Report customerImpactReport) {
        if (ticketRiskReport.getTotalTickets() == 0) {
            return AppStability.STABLE;
        }

        if (ticketRiskReport.getBugText().equals("NEGLIGIBLE") &&
                ticketRiskReport.getFeatureRequestText().equals("NEGLIGIBLE") &&
                ticketRiskReport.getUiFeedbackText().equals("NEGLIGIBLE") &&
                customerImpactReport.getBugScore() < 50 &&
                customerImpactReport.getFeatureRequestScore() < 50 &&
                customerImpactReport.getUiFeedbackScore() < 50) {
            return AppStability.STABLE;
        }

        if (ticketRiskReport.getBugText().equals("SIGNIFICANT") ||
                ticketRiskReport.getFeatureRequestText().equals("SIGNIFICANT") ||
                ticketRiskReport.getUiFeedbackText().equals("SIGNIFICANT")) {
            return AppStability.UNSTABLE;
        }

        return AppStability.PARTIALLY_STABLE;
    }
}
