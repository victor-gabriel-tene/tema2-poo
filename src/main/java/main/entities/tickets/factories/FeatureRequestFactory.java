package main.entities.tickets.factories;

import fileio.CommandInput;
import main.entities.Workflow;
import main.entities.tickets.TicketDirector;
import main.entities.tickets.TicketFactory;
import main.entities.tickets.builders.FeatureRequestBuilder;
import main.entities.tickets.types.FeatureRequest;

public class FeatureRequestFactory extends TicketFactory<FeatureRequest> {
    public FeatureRequestFactory(CommandInput commandInput, Workflow workflow) {
        super.setCommandInput(commandInput);
        super.setWorkflow(workflow);
    }

    @Override
    public FeatureRequest createTicket() {
        TicketDirector director = new TicketDirector(super.getCommandInput(), super.getWorkflow());
        FeatureRequestBuilder builder = new FeatureRequestBuilder();
        director.makeFeatureRequest(builder);
        return builder.getFeatureRequest();
    }
}
