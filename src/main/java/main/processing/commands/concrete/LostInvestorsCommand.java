package main.processing.commands.concrete;

import fileio.CommandInput;
import main.entities.Workflow;
import main.enums.Role;
import main.processing.commands.Command;

import java.util.List;

/**
 * Designs the lostInvestors command.
 * Used to implement the COMMAND design pattern.
 */
public class LostInvestorsCommand extends Command {
    public LostInvestorsCommand(final CommandInput commandInput, final Workflow workflow) {
        super(commandInput, workflow, List.of(Role.MANAGER));
    }

    /**
     * Executes the lostInvestors command.
     */
    @Override
    public void execute() {
        super.getWorkflow().setStopped(true);
    }
}
