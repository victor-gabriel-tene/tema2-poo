package main.processing.search.concrete;

import fileio.CommandInput;
import fileio.FilterInput;
import main.entities.Workflow;
import main.entities.milestones.Milestone;
import main.entities.tickets.Ticket;
import main.entities.users.User;
import main.entities.users.types.Developer;
import main.enums.Role;
import main.enums.TicketStatus;
import main.processing.exceptions.BaseException;
import main.processing.io.OutputHandler;
import main.processing.search.SearchingStrategy;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class TicketSearchingStrategy implements SearchingStrategy {
    @Override
    public void execute(CommandInput commandInput, Workflow workflow,
                        OutputHandler outputHandler) throws BaseException {
        User user = workflow.findUser(commandInput.getUsername());

        List<Ticket> ticketsToView = new ArrayList<>();

        switch (user.getRole()) {
            case DEVELOPER -> {
                List<Milestone> milestones = workflow.getMilestones().stream()
                        .filter(m -> m.getAssignedDevs().contains(user.getUsername()))
                        .toList();

                for (Milestone milestone : milestones) {
                    List<Ticket> tickets = milestone.getTickets().stream()
                            .map(ticketId -> workflow.getTickets().get(ticketId))
                            .filter(t -> t.getStatus().equals(TicketStatus.OPEN))
                            .toList();

                    ticketsToView.addAll(tickets);
                }
            }
            case MANAGER -> ticketsToView.addAll(workflow.getTickets());
        }

        final FilterInput filterInput = commandInput.getFilters();
        final List<Predicate<Ticket>> filterPredicates = new ArrayList<>();

        if (filterInput.getBusinessPriority() != null) {
            filterPredicates.add(ticket -> ticket.getBusinessPriority().equals(filterInput.getBusinessPriority()));
        }

        if (filterInput.getType() != null) {
            filterPredicates.add(ticket -> ticket.getType().equals(filterInput.getType()));
        }

        if (filterInput.getCreatedAt() != null) {
            filterPredicates.add(ticket -> ticket.getCreatedAt().equals(filterInput.getCreatedAt()));
        }

        if (filterInput.getCreatedBefore() != null) {
            filterPredicates.add(ticket -> ticket.getCreatedAt().isBefore(filterInput.getCreatedBefore()));
        }

        if (filterInput.getCreatedAfter() != null) {
            filterPredicates.add(ticket -> ticket.getCreatedAt().isAfter(filterInput.getCreatedAfter()));
        }

        if (filterInput.getAvailableForAssignment() != null && user.getRole() == Role.DEVELOPER) {
            Developer developer = workflow.getDevelopers().stream()
                    .filter(dev -> dev.getUsername().equals(commandInput.getUsername()))
                    .findFirst().orElse(null);
            if (developer == null) { return; }

            filterPredicates.add(ticket ->
                    Developer.expertiseAccess.get(developer.getExpertiseArea()).contains(ticket.getExpertiseArea())
                            && Developer.priorityAccess.get(developer.getSeniority()).contains(ticket.getBusinessPriority())
                            && Developer.ticketTypeAccess.get(developer.getSeniority()).contains(ticket.getType())
            );
        }

        HashMap<Ticket, List<String>> matchingKeywords = new HashMap<>();
        if (filterInput.getKeywords() != null) {
            for (Ticket ticket : ticketsToView) {
                for (String keyword : filterInput.getKeywords()) {
                    String[] titleWords = ticket.getTitle().split(" ");
                    for (String titleWord : titleWords) {
                        if (titleWord.toLowerCase().contains(keyword.toLowerCase())) {
                            matchingKeywords.putIfAbsent(ticket, new ArrayList<>());
                            matchingKeywords.get(ticket).add(titleWord);
                        }
                    }


                    if (ticket.getDescription() != null) {
                        String[] descriptionWords = ticket.getDescription().split(" ");
                        for (String descriptionWord : descriptionWords) {
                            if (descriptionWord.toLowerCase().contains(keyword.toLowerCase())) {
                                matchingKeywords.putIfAbsent(ticket, new ArrayList<>());
                                matchingKeywords.get(ticket).add(descriptionWord);
                            }
                        }
                    }
                }
            }

            filterPredicates.add(matchingKeywords::containsKey);
        }

        for (Predicate<Ticket> predicate : filterPredicates) {
            ticketsToView = ticketsToView.stream()
                    .filter(predicate)
                    .collect(Collectors.toCollection(ArrayList::new));
        }

        ticketsToView.sort(Comparator
                .comparing(Ticket::getCreatedAt)
                .thenComparing(Ticket::getId)
        );
        for (List<String> keywords : matchingKeywords.values()) {
            keywords.sort(String::compareTo);
        }

        outputHandler.ticketSearchOutput(ticketsToView, matchingKeywords);
    }
}
