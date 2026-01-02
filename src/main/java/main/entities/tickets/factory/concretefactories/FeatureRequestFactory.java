package main.entities.tickets.factory.concretefactories;

import fileio.CommandInput;
import main.entities.Workflow;
import main.entities.tickets.builder.TicketDirector;
import main.entities.tickets.builder.concretebuilders.FeatureRequestBuilder;
import main.entities.tickets.factory.TicketFactory;
import main.entities.tickets.types.FeatureRequest;

public class FeatureRequestFactory extends TicketFactory<FeatureRequest> {
    public FeatureRequestFactory(CommandInput commandInput, Workflow workflow) {
        super(commandInput, workflow);
    }

    @Override
    public FeatureRequest createTicket() {
        TicketDirector director = new TicketDirector(super.getCommandInput(), super.getWorkflow());
        FeatureRequestBuilder builder = new FeatureRequestBuilder();
        director.makeFeatureRequest(builder);
        return builder.getFeatureRequest();
    }
}
