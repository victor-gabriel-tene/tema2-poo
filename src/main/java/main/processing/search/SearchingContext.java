package main.processing.search;

import fileio.CommandInput;
import fileio.FilterInput;
import lombok.Getter;
import lombok.Setter;
import main.entities.Workflow;
import main.processing.io.OutputHandler;

@Getter
@Setter
public class SearchingContext {
    private final SearchingStrategy strategy;

    public SearchingContext(SearchingStrategy strategy) {
        this.strategy = strategy;
    }

    public void search(CommandInput commandInput, Workflow workflow, OutputHandler outputHandler) {
        strategy.execute(commandInput, workflow, outputHandler);
    }
}
