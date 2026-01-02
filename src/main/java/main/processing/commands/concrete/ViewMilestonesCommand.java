package main.processing.commands.concrete;

import fileio.CommandInput;
import main.entities.Workflow;
import main.entities.milestones.Milestone;
import main.entities.users.User;
import main.enums.Role;
import main.processing.commands.Command;

import main.processing.io.OutputHandler;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ViewMilestonesCommand extends Command {
    private final OutputHandler outputHandler;

    public ViewMilestonesCommand(CommandInput commandInput, Workflow workflow, OutputHandler outputHandler) {
        List<Role> roles = List.of(Role.MANAGER, Role.DEVELOPER);
        super(commandInput, workflow, roles);
        this.outputHandler = outputHandler;
    }

    @Override
    public void execute() {
        CommandInput commandInput = getCommandInput();
        Workflow workflow = getWorkflow();

        User user = workflow.findUser(commandInput.getUsername());

        final ArrayList<Milestone> milestonesToView = new ArrayList<>(workflow.getMilestones());
        milestonesToView.sort(Comparator.comparing(Milestone::getDueDate).thenComparing(Milestone::getName));

        switch (user.getRole()) {
            case MANAGER -> {
                outputHandler.viewMilestonesOutput(milestonesToView.stream()
                        .filter(milestone -> milestone.getCreatedBy().equals(user.getUsername()))
                        .toList()
                );
            }
            case DEVELOPER -> {
                outputHandler.viewMilestonesOutput(milestonesToView.stream()
                        .filter(milestone -> milestone.getAssignedDevs().contains(user.getUsername()))
                        .toList()
                );
            }
        }
    }
}
