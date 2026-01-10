package main.processing.search.concrete;

import fileio.CommandInput;
import fileio.FilterInput;
import main.entities.Workflow;
import main.entities.users.types.Developer;
import main.entities.users.types.Manager;
import main.processing.io.OutputHandler;
import main.processing.search.SearchingStrategy;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class DeveloperSearchingStrategy implements SearchingStrategy {
    @Override
    public void execute(CommandInput commandInput, Workflow workflow,
                        OutputHandler outputHandler) {
        Manager manager = workflow.getManagers().stream()
                .filter(m -> m.getUsername().equals(commandInput.getUsername()))
                .findFirst().orElse(null);
        if (manager == null) { return; }

        List<Developer> developersToView = manager.getSubordinates().stream()
                .map(name -> workflow.getDevelopers().stream()
                        .filter(d -> d.getUsername().equals(name))
                        .findFirst().orElse(null))
                .collect(Collectors.toCollection(ArrayList::new));

        final FilterInput filterInput = commandInput.getFilters();
        final List<Predicate<Developer>> filterPredicates = new ArrayList<>();

        if (filterInput.getExpertiseArea() != null) {
            filterPredicates.add(developer ->
                    developer.getExpertiseArea().equals(filterInput.getExpertiseArea()));
        }

        if (filterInput.getSeniority() != null) {
            filterPredicates.add(developer ->
                    developer.getSeniority().equals(filterInput.getSeniority()));
        }

        if (filterInput.getPerformanceScoreAbove() != null) {
            filterPredicates.add(developer ->
                    developer.getPerformanceScore()
                            .compareTo(filterInput.getPerformanceScoreAbove()) >= 0);
        }

        if (filterInput.getPerformanceScoreBelow() != null) {
            filterPredicates.add(developer ->
                    developer.getPerformanceScore()
                            .compareTo(filterInput.getPerformanceScoreBelow()) <= 0);
        }

        for (Predicate<Developer> predicate : filterPredicates) {
            developersToView = developersToView.stream()
                    .filter(predicate)
                    .collect(Collectors.toCollection(ArrayList::new));
        }

        developersToView.sort(Comparator.comparing(Developer::getUsername));

        outputHandler.developerSearchOutput(developersToView);
    }
}
