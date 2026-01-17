package main.processing.commands.concrete;

import fileio.CommandInput;
import main.entities.Workflow;
import main.enums.AppStability;
import main.enums.ReportType;
import main.enums.Role;
import main.processing.commands.Command;
import main.processing.io.OutputHandler;
import main.processing.reports.TicketsReport;
import main.processing.reports.visitors.ticketvisitors.concrete.CustomerImpactVisitor;
import main.processing.reports.visitors.ticketvisitors.concrete.TicketRiskVisitor;

import java.util.List;

/**
 * Designs the appStabilityReport command.
 * Used to implement the COMMAND design pattern.
 */
public class AppStabilityReportCommand extends Command {
    private final OutputHandler outputHandler;

    public AppStabilityReportCommand(final CommandInput commandInput, final Workflow workflow,
                                     final OutputHandler outputHandler) {
        super(commandInput, workflow, List.of(Role.MANAGER));
        this.outputHandler = outputHandler;
    }

    /**
     * Executes the appStabilityReport command.
     */
    @Override
    public void execute() {
        Workflow workflow = getWorkflow();

        TicketRiskVisitor ticketRiskVisitor = new TicketRiskVisitor();
        CustomerImpactVisitor customerImpactVisitor = new CustomerImpactVisitor();

        TicketsReport ticketRiskReport = new TicketsReport(ReportType.TICKET_RISK,
                ticketRiskVisitor, workflow);
        TicketsReport customerImpactReport = new TicketsReport(ReportType.CUSTOMER_IMPACT,
                customerImpactVisitor, workflow);

        AppStability stability = computeStability(ticketRiskReport, customerImpactReport);
        outputHandler.appStabilityReportOutput(ticketRiskReport, customerImpactReport, stability);

        if (stability == AppStability.STABLE) {
            workflow.setStopped(true);
        }
    }

    /**
     * Computes the stability of the application.
     * @param ticketRiskReport the TicketRisk report used to determine the app stability.
     * @param customerImpactReport the ConsumerImpact report used to determine the app stability.
     * @return the application stability.
     */
    private AppStability computeStability(final TicketsReport ticketRiskReport,
                                          final TicketsReport customerImpactReport) {
        final int scoreThreshold = 50;

        if (ticketRiskReport.getTotalTickets() == 0) {
            return AppStability.STABLE;
        }

        if (ticketRiskReport.getBugText().equals("NEGLIGIBLE")
                && ticketRiskReport.getFeatureRequestText().equals("NEGLIGIBLE")
                && ticketRiskReport.getUiFeedbackText().equals("NEGLIGIBLE")
                && customerImpactReport.getBugScore() < scoreThreshold
                && customerImpactReport.getFeatureRequestScore() < scoreThreshold
                && customerImpactReport.getUiFeedbackScore() < scoreThreshold) {
            return AppStability.STABLE;
        }

        if (ticketRiskReport.getBugText().equals("SIGNIFICANT")
                || ticketRiskReport.getFeatureRequestText().equals("SIGNIFICANT")
                || ticketRiskReport.getUiFeedbackText().equals("SIGNIFICANT")) {
            return AppStability.UNSTABLE;
        }

        return AppStability.PARTIALLY_STABLE;
    }
}
