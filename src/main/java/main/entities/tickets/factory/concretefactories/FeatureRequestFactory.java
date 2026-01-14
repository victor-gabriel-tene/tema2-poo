package main.entities.tickets.factory.concretefactories;

import fileio.CommandInput;
import main.entities.Workflow;
import main.entities.tickets.builder.TicketDirector;
import main.entities.tickets.builder.concretebuilders.FeatureRequestBuilder;
import main.entities.tickets.factory.TicketFactory;
import main.entities.tickets.types.FeatureRequest;

/**
 * Defines the feature request factory.
 * Used to implement the FACTORY design pattern.
 */
public class FeatureRequestFactory extends TicketFactory<FeatureRequest> {
    public FeatureRequestFactory(final CommandInput commandInput,  final Workflow workflow) {
        super(commandInput, workflow);
    }

    /**
     * Creates a feature request.
     * @return the created feature request.
     */
    @Override
    public FeatureRequest createTicket() {
        TicketDirector director = new TicketDirector(super.getCommandInput(), super.getWorkflow());
        FeatureRequestBuilder builder = new FeatureRequestBuilder();
        director.makeFeatureRequest(builder);
        return builder.getFeatureRequest();
    }
}
