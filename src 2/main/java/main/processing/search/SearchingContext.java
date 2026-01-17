package main.processing.search;

import fileio.CommandInput;
import lombok.Getter;
import lombok.Setter;
import main.entities.Workflow;
import main.processing.io.OutputHandler;

/**
 * Defines the searching context that has a strategy to be executed.
 * Used to implement the STRATEGY design pattern.
 */
@Getter
@Setter
public class SearchingContext {
    private final SearchingStrategy strategy;

    public SearchingContext(final SearchingStrategy strategy) {
        this.strategy = strategy;
    }

    /**
     * Implements the search using the current strategy.
     * @param commandInput the input of the search command.
     * @param workflow the application database.
     * @param outputHandler the output handler.
     */
    public void search(final CommandInput commandInput, final Workflow workflow,
                       final OutputHandler outputHandler) {
        strategy.execute(commandInput, workflow, outputHandler);
    }
}
