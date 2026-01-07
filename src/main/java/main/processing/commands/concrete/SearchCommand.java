package main.processing.commands.concrete;

import fileio.CommandInput;
import main.entities.Workflow;
import main.enums.Role;
import main.enums.SearchType;
import main.processing.commands.Command;
import main.processing.io.OutputHandler;
import main.processing.search.SearchingContext;
import main.processing.search.SearchingStrategy;
import main.processing.search.concrete.DeveloperSearchingStrategy;
import main.processing.search.concrete.TicketSearchingStrategy;

import java.util.List;

public class SearchCommand extends Command {
    private final OutputHandler outputHandler;

    public SearchCommand(CommandInput commandInput, Workflow workflow, OutputHandler outputHandler) {
        List<Role> roles = List.of(Role.DEVELOPER, Role.MANAGER);
        super(commandInput, workflow, roles);
        this.outputHandler = outputHandler;
    }

    @Override
    public void execute() {
        CommandInput commandInput = getCommandInput();
        Workflow workflow = getWorkflow();

        SearchType searchType = commandInput.getFilters().getSearchType();
        SearchingStrategy strategy = switch (searchType) {
            case DEVELOPER -> new DeveloperSearchingStrategy();
            case TICKET -> new TicketSearchingStrategy();
        };

        final SearchingContext context = new SearchingContext(strategy);
        context.search(commandInput, workflow, outputHandler);
    }
}
