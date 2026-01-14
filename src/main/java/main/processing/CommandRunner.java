package main.processing;

import com.fasterxml.jackson.databind.node.ObjectNode;
import fileio.CommandInput;
import main.entities.users.User;
import main.entities.Workflow;
import main.processing.commands.Command;
import main.processing.commands.CommandInvoker;
import main.processing.exceptions.BaseException;
import main.processing.io.InputHandler;
import main.processing.io.OutputHandler;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

/**
 * Reads the user and command input using the InputHandler, executes the given commands while also
 * keeping the state of the application and its database up to date and prints different messages
 * to the output using the OutputHandler.
 */
public class CommandRunner {
    private final String usersPath;
    private final String commandsPath;
    private final List<ObjectNode> outputs;
    private final Workflow workflow;

    public CommandRunner(final String usersPath, final String commandsPath,
                         final List<ObjectNode> outputs) {
        this.usersPath = usersPath;
        this.commandsPath = commandsPath;
        this.outputs = outputs;
        this.workflow = Workflow.getInstance();
    }

    /**
     * Runs the entire application.
     * @throws IOException the exception thrown by the InputHandler while reading.
     * @throws BaseException the exception thrown by the given commands.
     */
    public void run() throws IOException, BaseException {
        OutputHandler outputHandler = new OutputHandler(outputs, workflow);
        InputHandler inputHandler = new InputHandler(usersPath, commandsPath, workflow,
                outputHandler);
        CommandInvoker invoker = new CommandInvoker();

        workflow.reset();
        inputHandler.getInput();

        workflow.startTestingPhase(workflow.getCommands().getFirst().getCommandInput()
                .getTimestamp());

        LocalDate lastTimestamp = workflow.getCommands().getFirst()
                .getCommandInput().getTimestamp().minusDays(1);

        for (Command command : workflow.getCommands()) {
            if (workflow.isStopped()) {
                break;
            }

            CommandInput commandInput = command.getCommandInput();
            outputHandler.setCommandInput(commandInput);
            workflow.updatePhase(commandInput.getTimestamp());
            workflow.updateMilestones(lastTimestamp, commandInput.getTimestamp());

            try {
                User user = workflow.findUser(commandInput.getUsername());
                workflow.checkPermissions(command, user);

                invoker.setCommand(command);
                invoker.executeCommand();

                workflow.updateMilestones(commandInput.getTimestamp());
            } catch (BaseException e) {
                outputHandler.errorOutput(e.getMessage());
            }

            lastTimestamp = commandInput.getTimestamp();
        }
    }
}
