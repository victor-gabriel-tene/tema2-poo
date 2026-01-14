package main.processing.commands.concrete;

import fileio.CommandInput;
import main.entities.Workflow;
import main.enums.MilestoneStatus;
import main.enums.Role;
import main.processing.commands.Command;
import main.processing.exceptions.TestingPhaseException;

import java.util.List;

/**
 * Designs the startTestingPhase command.
 * Used to implement the COMMAND design pattern.
 */
public class StartTestingPhaseCommand extends Command {
    public StartTestingPhaseCommand(final CommandInput commandInput, final Workflow workflow) {
        super(commandInput, workflow, List.of(Role.MANAGER));
    }

    /**
     * Executes the startTestingPhase command.
     * @throws TestingPhaseException exception thrown by the current command.
     */
    @Override
    public void execute() throws TestingPhaseException {
        CommandInput commandInput = getCommandInput();
        Workflow workflow = getWorkflow();

        int activeMilestonesCount = (int) workflow.getMilestones().stream()
                .filter(milestone -> milestone.getStatus().equals(MilestoneStatus.ACTIVE))
                .count();

        if (activeMilestonesCount != 0) {
            throw new TestingPhaseException("Cannot start a new testing phase.");
        }

        workflow.startTestingPhase(commandInput.getTimestamp());
    }
}
