package main.processing.commands.concrete;

import com.fasterxml.jackson.databind.ser.Serializers;
import fileio.CommandInput;
import main.entities.Workflow;
import main.entities.users.User;
import main.entities.users.types.Developer;
import main.entities.users.types.Manager;
import main.enums.Role;
import main.processing.commands.Command;
import main.processing.exceptions.BaseException;
import main.processing.io.OutputHandler;
import main.processing.reports.DeveloperReport;
import main.processing.reports.visitors.developervisitors.PerformanceVisitor;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class GeneratePerformanceReportCommand extends Command {
    private final OutputHandler outputHandler;

    public GeneratePerformanceReportCommand(CommandInput commandInput, Workflow workflow,
                                            OutputHandler outputHandler) {
        List<Role> roles = List.of(Role.MANAGER);
        super(commandInput, workflow, roles);
        this.outputHandler = outputHandler;
    }

    @Override
    public void execute() throws BaseException {
        CommandInput commandInput = getCommandInput();
        Workflow workflow = getWorkflow();

        Manager manager = workflow.getManagers().stream()
                .filter(m -> m.getUsername().equals(commandInput.getUsername()))
                .findFirst().orElse(null);
        if (manager == null) { return; }

        PerformanceVisitor visitor = new PerformanceVisitor();
        List<Developer> developers = manager.getSubordinates().stream()
                .map(developerName -> workflow.getDevelopers().stream()
                            .filter(developer -> developer.getUsername().equals(developerName))
                            .findFirst().orElse(null))
                .toList();

        final List<DeveloperReport> reports = new ArrayList<>();
        for (Developer developer : developers) {
            DeveloperReport report = new DeveloperReport(
                    developer, commandInput.getTimestamp().minusMonths(1).getMonth(),
                    visitor, workflow
            );
            reports.add(report);
        }

        reports.sort(Comparator.comparing(DeveloperReport::getUsername));
        outputHandler.performanceReportOutput(reports);
    }
}
