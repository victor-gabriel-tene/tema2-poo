package main.processing.runner;

import com.fasterxml.jackson.databind.node.ObjectNode;
import fileio.CommandInput;
import fileio.InputLoader;
import fileio.UserInput;
import main.processing.commands.Command;
import main.processing.commands.CommandInvoker;
import main.processing.commands.concrete.ReportTicketCommand;
import main.processing.commands.concrete.ViewTicketsCommand;
import main.processing.exceptions.DeniedPermissionsException;
import main.processing.exceptions.InexistentUserException;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static main.processing.commands.CommandUtils.checkPermissions;
import static main.processing.commands.CommandUtils.findUser;

public class CommandRunner {
    private final String usersPath;
    private final String commandsPath;
    private final List<ObjectNode> outputs;

    public CommandRunner(String usersPath, String commandsPath, List<ObjectNode> outputs) {
        this.usersPath = usersPath;
        this.commandsPath = commandsPath;
        this.outputs = outputs;
    }

    public void run() throws IOException, RuntimeException {
        InputLoader inputLoader = new InputLoader(usersPath, commandsPath);
        ArrayList<UserInput> userInputs = inputLoader.getUsers();
        ArrayList<CommandInput> commandInputs = inputLoader.getCommands();

        CommandInvoker invoker = new CommandInvoker();
        OutputHandler handler = new OutputHandler(outputs);

        for (CommandInput commandInput : commandInputs) {
            handler.setCommandInput(commandInput);

            String commandName = commandInput.getCommand();
            String username = commandInput.getUsername();
            String timestamp = commandInput.getTimestamp();

            try {
                UserInput userInput = findUser(userInputs, username);

                Command command = switch (commandName) {
                    case "reportTicket" -> new ReportTicketCommand(commandInput);
                    case "viewTicket" -> new ViewTicketsCommand();
                    default -> null;
                };

                checkPermissions(command, userInput.getRole());

                invoker.setCommand(command);
                invoker.executeCommand();
            } catch (InexistentUserException | DeniedPermissionsException e) {
                handler.errorOutput(e.getMessage());
            }
        }
    }
}
