package main.processing.runner;

import com.fasterxml.jackson.databind.node.ObjectNode;
import fileio.CommandInput;
import fileio.InputLoader;
import fileio.UserInput;
import main.enums.Phase;
import main.entities.Workflow;
import main.processing.commands.Command;
import main.processing.commands.CommandInvoker;
import main.processing.commands.concrete.ReportTicketCommand;
import main.processing.commands.concrete.ViewTicketsCommand;
import main.processing.exceptions.BaseException;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static main.entities.Workflow.checkPermissions;
import static main.entities.Workflow.findUser;

public class CommandRunner {
    private final String usersPath;
    private final String commandsPath;
    private final List<ObjectNode> outputs;
    private final Workflow workflow;

    public CommandRunner(String usersPath, String commandsPath, List<ObjectNode> outputs) {
        this.usersPath = usersPath;
        this.commandsPath = commandsPath;
        this.outputs = outputs;
        this.workflow = Workflow.getInstance();
    }

    public void run() throws IOException, BaseException {
        // obtains the input from the JSON file
        InputLoader inputLoader = new InputLoader(usersPath, commandsPath);
        ArrayList<UserInput> userInputs = inputLoader.getUsers();
        ArrayList<CommandInput> commandInputs = inputLoader.getCommands();
        System.out.println(userInputs);
        System.out.println(commandInputs);

//        // initializes the command invoker and the output handler
//        CommandInvoker invoker = new CommandInvoker();
//        OutputHandler handler = new OutputHandler(outputs);
//
//        workflow.setPhase(Phase.TESTING);
//        workflow.setPhaseStart(LocalDate.parse(commandInputs.getFirst().getTimestamp()));
//        workflow.setPhaseEnd(workflow.getPhaseStart().plusDays(Workflow.TESTING_PHASE_DURATION));
//
//        for (CommandInput commandInput : commandInputs) {
//            handler.setCommandInput(commandInput);
//
//            String commandName = commandInput.getCommand();
//            String username = commandInput.getUsername();
//            String timestamp = commandInput.getTimestamp();
//
//            try {
//                UserInput userInput = findUser(userInputs, username);
//
//                Command command = switch (commandName) {
//                    case "reportTicket" -> new ReportTicketCommand(commandInput, workflow);
//                    case "viewTicket" -> new ViewTicketsCommand();
//                    default -> null;
//                };
//
//                checkPermissions(command, userInput.getRole());
//
//                invoker.setCommand(command);
//                invoker.executeCommand();
//            } catch (BaseException e) {
//                handler.errorOutput(e.getMessage());
//            }
//        }
    }
}
