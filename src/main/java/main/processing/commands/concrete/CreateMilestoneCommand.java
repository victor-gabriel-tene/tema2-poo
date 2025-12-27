package main.processing.commands.concrete;

import fileio.CommandInput;
import main.entities.Workflow;
import main.enums.Role;
import main.processing.commands.Command;
import main.processing.exceptions.BaseException;

import java.util.List;

public class CreateMilestoneCommand extends Command {
    public CreateMilestoneCommand(CommandInput commandInput, Workflow workflow) {
        List<Role> roles = List.of(Role.MANAGER);
        super(commandInput, workflow, roles);
    }

    @Override
    public void execute() throws BaseException {

    }
}
