package main.processing.commands.concrete;

import fileio.CommandInput;
import main.entities.Workflow;
import main.enums.MilestoneStatus;
import main.enums.Role;
import main.processing.commands.Command;
import main.processing.exceptions.TestingPhaseException;

import java.util.List;

public class StartTestingPhaseCommand extends Command {
    public StartTestingPhaseCommand(CommandInput commandInput, Workflow workflow) {
        List<Role> roles = List.of(Role.MANAGER);
        super(commandInput, workflow, roles);
    }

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
