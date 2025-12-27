package main.processing;

import com.fasterxml.jackson.databind.node.ObjectNode;
import fileio.CommandInput;
import main.entities.users.User;
import main.enums.Phase;
import main.entities.Workflow;
import main.processing.commands.Command;
import main.processing.commands.CommandInvoker;
import main.processing.exceptions.BaseException;
import main.processing.io.InputHandler;
import main.processing.io.OutputHandler;

import java.io.IOException;
import java.util.List;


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
        InputHandler inputHandler = new InputHandler(usersPath, commandsPath, workflow);
        OutputHandler outputHandler = new OutputHandler(outputs);
        CommandInvoker invoker = new CommandInvoker();

        inputHandler.getInput();

        workflow.setPhase(Phase.TESTING);
        workflow.setPhaseStart(workflow.getCommands().getFirst().getCommandInput().getTimestamp());
        workflow.setPhaseEnd(workflow.getPhaseStart().plusDays(Workflow.TESTING_PHASE_DURATION));

        for (Command command : workflow.getCommands()) {
            CommandInput commandInput = command.getCommandInput();
            outputHandler.setCommandInput(commandInput);

            try {
                User user = workflow.findUser(commandInput.getUsername());
                workflow.checkPermissions(command, user);

                invoker.setCommand(command);
                invoker.executeCommand();
            } catch (BaseException e) {
                outputHandler.errorOutput(e.getMessage());
            }
        }
    }
}
