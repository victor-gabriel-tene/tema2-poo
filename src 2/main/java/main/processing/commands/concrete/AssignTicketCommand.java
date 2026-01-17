package main.processing.commands.concrete;

import fileio.CommandInput;
import main.entities.Workflow;
import main.entities.milestones.Milestone;
import main.entities.milestones.Repartition;
import main.entities.tickets.Action;
import main.entities.tickets.Ticket;
import main.entities.users.types.Developer;
import main.enums.Expertise;
import main.enums.Role;
import main.enums.Seniority;
import main.enums.TicketStatus;
import main.processing.commands.Command;
import main.processing.exceptions.BaseException;
import main.processing.exceptions.ExpertiseAssignationException;
import main.processing.exceptions.SeniorityAssignationException;
import main.processing.exceptions.OpenTicketAssignationException;
import main.processing.exceptions.MilestoneAssignationException;
import main.processing.exceptions.BlockedMilestoneAssignationException;


import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Designs the assignTicket command.
 * Used to implement the COMMAND design pattern.
 */
public class AssignTicketCommand extends Command {
    public AssignTicketCommand(final CommandInput commandInput, final Workflow workflow) {
        super(commandInput, workflow, List.of(Role.DEVELOPER));
    }

    /**
     * Executes the assignTicket command.
     * @throws BaseException exception thrown by the current command.
     */
    @Override
    public void execute() throws BaseException {
        CommandInput commandInput = getCommandInput();
        Workflow workflow = getWorkflow();

        Developer developer = workflow.getDevelopers().stream()
                .filter(dev -> dev.getUsername().equals(commandInput.getUsername()))
                .findFirst().orElse(null);
        if (developer == null) {
            return;
        }

        Ticket ticket = workflow.getTickets().stream()
                .filter(t -> t.getId().equals(commandInput.getTicketID()))
                .findFirst().orElse(null);
        if (ticket == null) {
            return;
        }

        if (!Developer.EXPERTISE_ACCESS.get(developer.getExpertiseArea())
                .contains(ticket.getExpertiseArea())) {
            StringBuilder errorMessage = new StringBuilder();

            errorMessage.append("Developer ").append(developer.getUsername())
                    .append(" cannot assign ticket ").append(ticket.getId())
                    .append(" due to expertise area. ");

            List<Expertise> requiredAreas = Developer.EXPERTISE_ACCESS.entrySet().stream()
                    .filter(entry -> entry.getValue()
                            .contains(ticket.getExpertiseArea()))
                    .map(Map.Entry::getKey)
                    .sorted(Comparator.comparing(Expertise::name))
                    .toList();

            errorMessage.append("Required: ").append(requiredAreas.stream()
                    .map(Expertise::name)
                    .collect(Collectors.joining(", "))
            );

            errorMessage.append("; Current: ").append(developer.getExpertiseArea()).append(".");

            throw new ExpertiseAssignationException(errorMessage.toString());
        }

        if (!Developer.PRIORITY_ACCESS.get(developer.getSeniority())
                .contains(ticket.getBusinessPriority())
            || !Developer.TICKET_TYPE_ACCESS.get(developer.getSeniority())
                .contains(ticket.getType())
        ) {
            StringBuilder errorMessage = new StringBuilder();

            errorMessage.append("Developer ").append(developer.getUsername())
                    .append(" cannot assign ticket ").append(ticket.getId())
                    .append(" due to seniority level. ");

            Set<Seniority> requiredLevels1 = Developer.PRIORITY_ACCESS.entrySet().stream()
                    .filter(entry -> entry.getValue().contains(ticket.getBusinessPriority()))
                    .map(Map.Entry::getKey)
                    .collect(Collectors.toSet());

            Set<Seniority> requiredLevels2 = Developer.TICKET_TYPE_ACCESS.entrySet().stream()
                    .filter(entry -> entry.getValue().contains(ticket.getType()))
                    .map(Map.Entry::getKey)
                    .collect(Collectors.toSet());

            List<Seniority> requiredLevels = requiredLevels1.stream()
                    .filter(requiredLevels2::contains)
                    .sorted(Comparator.comparing(Seniority::name))
                    .toList();

            errorMessage.append("Required: ").append(requiredLevels.stream()
                    .map(Seniority::name)
                    .collect(Collectors.joining(", "))
            );

            errorMessage.append("; Current: ").append(developer.getSeniority()).append(".");

            throw new SeniorityAssignationException(errorMessage.toString());
        }

        if (!ticket.getStatus().equals(TicketStatus.OPEN)) {
            throw new OpenTicketAssignationException("Only OPEN tickets can be assigned.");
        }

        Milestone milestone = workflow.getMilestones().stream()
                .filter(m -> m.getTickets().contains(commandInput.getTicketID()))
                .findFirst().orElse(null);
        if (milestone == null) {
            return;
        }

        if (!milestone.getAssignedDevs().contains(developer.getUsername())) {
            throw new MilestoneAssignationException("Developer "
                    + developer.getUsername()
                    + " is not assigned to milestone "
                    + milestone.getName()
                    + "."
            );
        }

        if (milestone.getIsBlocked()) {
            throw new BlockedMilestoneAssignationException("Cannot assign ticket "
                    + ticket.getId()
                    + " from blocked milestone "
                    + milestone.getName()
                    + "."
            );
        }

        ticket.setStatus(TicketStatus.IN_PROGRESS);
        ticket.setAssignedAt(commandInput.getTimestamp());
        ticket.setAssignedTo(commandInput.getUsername());
        if (ticket.getActions().isEmpty()
                || !ticket.getActions().getLast().getAction().equals("DE-ASSIGNED")) {
            ticket.getActions().add(
                    Action.builder()
                            .action("ASSIGNED")
                            .by(commandInput.getUsername())
                            .timestamp(commandInput.getTimestamp())
                            .build()
            );
            ticket.getActions().add(
                    Action.builder()
                            .action("STATUS_CHANGED")
                            .fromStatus(TicketStatus.OPEN)
                            .toStatus(TicketStatus.IN_PROGRESS)
                            .by(commandInput.getUsername())
                            .timestamp(commandInput.getTimestamp())
                            .build()
            );
        }

        Repartition currentRepartition = milestone.getRepartition().stream()
                .filter(rep -> rep.getDeveloper().equals(commandInput.getUsername()))
                .findFirst().orElse(null);
        if (currentRepartition == null) {
            return;
        }

        currentRepartition.getAssignedTickets().add(commandInput.getTicketID());
        currentRepartition.getAssignedTickets().sort(Integer::compareTo);
        milestone.getRepartition().sort(Comparator
                .comparingInt((Repartition repartition) -> repartition.getAssignedTickets().size())
                .thenComparing(Repartition::getDeveloper)
        );
    }
}
