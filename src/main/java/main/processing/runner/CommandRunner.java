package main.processing.runner;

import com.fasterxml.jackson.databind.node.ObjectNode;
import fileio.CommandInput;
import fileio.InputLoader;
import fileio.UserInput;
import main.processing.commands.Command;
import main.processing.commands.CommandInvoker;
import main.processing.commands.concrete.ReportTicket;
import main.processing.commands.concrete.ViewTickets;
import main.processing.errors.InexistentUserException;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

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
        ArrayList<UserInput> users = inputLoader.getUsers();
        ArrayList<CommandInput> commands = inputLoader.getCommands();

        CommandInvoker invoker = new CommandInvoker();

        for (CommandInput commandInput : commands) {
            String commandName = commandInput.getCommand();
            String username = commandInput.getUsername();
            String timestamp = commandInput.getTimestamp();

            try {
                UserInput userInput = findUser(users, username);

                Command command = switch (commandName) {
                    case "reportTicket" -> new ReportTicket(commandInput);
                    case "viewTicket" -> new ViewTickets();
                    default -> null;
                };

                invoker.setCommand(command);
                invoker.executeCommand();
            } catch (InexistentUserException e) {
                OutputHandler handler = new OutputHandler(commandInput, outputs);
                handler.errorOutput("The user " + username + " does not exist.");
            }
        }
    }
}
