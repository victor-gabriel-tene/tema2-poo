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
import java.util.stream.Collectors;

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

        List<Milestone> milestonesToView = new ArrayList<>();

        switch (user.getRole()) {
            case MANAGER -> milestonesToView = workflow.getMilestones().stream()
                    .filter(milestone -> milestone.getCreatedBy().equals(user.getUsername()))
                    .map(Milestone::new)
                    .collect(Collectors.toCollection(ArrayList::new));
            case DEVELOPER -> milestonesToView = workflow.getMilestones().stream()
                    .filter(milestone -> milestone.getAssignedDevs().contains(user.getUsername()))
                    .map(Milestone::new)
                    .collect(Collectors.toCollection(ArrayList::new));
        }

        milestonesToView.sort(Comparator.comparing(Milestone::getDueDate).thenComparing(Milestone::getName));
        for (Milestone milestone : milestonesToView) {
            milestone.getTickets().sort(Integer::compareTo);
            milestone.getOpenTickets().sort(Integer::compareTo);
            milestone.getClosedTickets().sort(Integer::compareTo);
        }

        outputHandler.viewMilestonesOutput(milestonesToView);
    }
}
