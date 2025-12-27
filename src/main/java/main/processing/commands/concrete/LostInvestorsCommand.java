package main.processing.commands.concrete;

import fileio.CommandInput;
import main.entities.Workflow;
import main.enums.Role;
import main.processing.commands.Command;

import java.util.List;

public class LostInvestorsCommand extends Command {
    public LostInvestorsCommand(CommandInput commandInput, Workflow workflow) {
        List<Role> roles = List.of(Role.MANAGER);
        super(commandInput, workflow, roles);
    }

    @Override
    public void execute() {
        super.getWorkflow().setStopped(true);
    }
}
