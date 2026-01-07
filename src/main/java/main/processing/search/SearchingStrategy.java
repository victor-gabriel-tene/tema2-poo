package main.processing.search;

import fileio.CommandInput;
import main.entities.Workflow;
import main.processing.exceptions.BaseException;
import main.processing.io.OutputHandler;

public interface SearchingStrategy {
    void execute(CommandInput commandInput, Workflow workflow, OutputHandler outputHandler);
}
