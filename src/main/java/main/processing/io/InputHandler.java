package main.processing.io;

import fileio.CommandInput;
import fileio.InputLoader;
import fileio.UserInput;
import lombok.Getter;
import main.entities.Workflow;
import main.entities.users.factory.concretefactories.DeveloperFactory;
import main.entities.users.factory.concretefactories.ManagerFactory;
import main.entities.users.factory.concretefactories.ReporterFactory;
import main.entities.users.types.Developer;
import main.entities.users.types.Manager;
import main.entities.users.types.Reporter;
import main.enums.Role;
import main.processing.commands.Command;
import main.processing.commands.concrete.*;

import java.io.IOException;
import java.util.ArrayList;

@Getter
public class InputHandler {
    private final String usersPath;
    private final String commandsPath;
    private final Workflow workflow;
    private final OutputHandler outputHandler;

    public InputHandler(String usersPath, String commandsPath, Workflow workflow,
                        OutputHandler outputHandler) {
        this.usersPath = usersPath;
        this.commandsPath = commandsPath;
        this.workflow = workflow;
        this.outputHandler = outputHandler;
    }

    public void getInput() throws IOException {
        InputLoader inputLoader = new InputLoader(usersPath, commandsPath);
        ArrayList<UserInput> userInputs = inputLoader.getUsers();
        ArrayList<CommandInput> commandInputs = inputLoader.getCommands();

        for (UserInput userInput : userInputs) {
            switch (userInput.getRole()) {
                case Role.REPORTER -> {
                    Reporter reporter = new ReporterFactory(userInput, workflow).createUser();
                    workflow.getUsers().add(reporter);
                    workflow.getReporters().add(reporter);
                }
                case Role.DEVELOPER -> {
                    Developer developer = new DeveloperFactory(userInput, workflow).createUser();
                    workflow.getUsers().add(developer);
                    workflow.getDevelopers().add(developer);
                }
                case Role.MANAGER -> {
                    Manager manager = new ManagerFactory(userInput, workflow).createUser();
                    workflow.getUsers().add(manager);
                    workflow.getManagers().add(manager);
                }
            };
        }

        for (CommandInput commandInput : commandInputs) {
            Command command = switch (commandInput.getCommand()) {
                case "reportTicket" -> new ReportTicketCommand(commandInput, workflow);
                case "viewTickets" ->
                        new ViewTicketsCommand(commandInput, workflow, outputHandler);
                case "lostInvestors" -> new LostInvestorsCommand(commandInput, workflow);
                case "createMilestone" -> new CreateMilestoneCommand(commandInput, workflow);
                case "viewMilestones" ->
                        new ViewMilestonesCommand(commandInput, workflow, outputHandler);
                case "assignTicket" -> new AssignTicketCommand(commandInput, workflow);
                case "undoAssignTicket" -> new UndoAssignTicketCommand(commandInput, workflow);
                case "viewAssignedTickets" ->
                        new ViewAssignedTicketsCommand(commandInput, workflow, outputHandler);
                case "addComment" -> new AddCommentCommand(commandInput, workflow);
                case "undoAddComment" -> new UndoAddCommentCommand(commandInput, workflow);
                case "changeStatus" -> new ChangeStatusCommand(commandInput, workflow);
                case "undoChangeStatus" -> new UndoChangeStatusCommand(commandInput, workflow);
                case "viewTicketHistory" ->
                        new ViewTicketHistoryCommand(commandInput, workflow, outputHandler);
                case "search" ->
                        new SearchCommand(commandInput, workflow, outputHandler);
                case "viewNotifications" ->
                        new ViewNotificationsCommand(commandInput, workflow, outputHandler);
                case "generateCustomerImpactReport" ->
                        new GenerateCustomerImpactReportCommand(commandInput, workflow,
                                outputHandler);
                case "generateTicketRiskReport" ->
                        new GenerateTicketRiskReportCommand(commandInput, workflow, outputHandler);
                case "generateResolutionEfficiencyReport" ->
                        new GenerateResolutionEfficiencyReportCommand(commandInput, workflow,
                                outputHandler);
                case "appStabilityReport" -> new AppStabilityReportCommand(commandInput, workflow,
                        outputHandler);
                case "generatePerformanceReport" ->
                        new GeneratePerformanceReportCommand(commandInput, workflow,
                                outputHandler);
                case "startTestingPhase" -> new StartTestingPhaseCommand(commandInput, workflow);
                default -> null;
            };

            if (command == null) {
                continue;
            }

            workflow.getCommands().add(command);
        }
    }
}
