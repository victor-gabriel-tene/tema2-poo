package main.processing.search;

import fileio.CommandInput;
import main.entities.Workflow;
import main.processing.io.OutputHandler;

/**
 * Defines the interface that is implemented by the two specific searching algorithms:
 * the developer and the ticket searching algorithms.
 * Used to implement the STRATEGY design pattern.
 */
public interface SearchingStrategy {
    /**
     * Executes a specific searching algorithm.
     * @param commandInput the input of the search command.
     * @param workflow the application database.
     * @param outputHandler the output handler.
     */
    void execute(CommandInput commandInput, Workflow workflow, OutputHandler outputHandler);
}
