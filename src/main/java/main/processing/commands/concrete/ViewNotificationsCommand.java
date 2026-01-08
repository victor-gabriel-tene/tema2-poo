package main.processing.commands.concrete;

import fileio.CommandInput;
import main.entities.Workflow;
import main.entities.users.types.Developer;
import main.enums.Role;
import main.processing.commands.Command;
import main.processing.io.OutputHandler;

import java.util.List;

public class ViewNotificationsCommand extends Command {
    private final OutputHandler outputHandler;

    public ViewNotificationsCommand(CommandInput commandInput, Workflow workflow,
                                    OutputHandler outputHandler) {
        List<Role> roles = List.of(Role.DEVELOPER);
        super(commandInput, workflow, roles);
        this.outputHandler = outputHandler;
    }

    @Override
    public void execute() {
        CommandInput commandInput = getCommandInput();
        Workflow workflow = getWorkflow();

        Developer developer = workflow.getDevelopers().stream()
                .filter(dev -> dev.getUsername().equals(commandInput.getUsername()))
                .findFirst().orElse(null);
        if (developer == null) { return; }

        outputHandler.viewNotificationsOutput(developer.getNotifications());
        developer.getNotifications().clear();
    }
}
