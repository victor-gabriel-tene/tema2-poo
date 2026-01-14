package main.entities.users.factory.concretefactories;

import fileio.UserInput;
import main.entities.Workflow;
import main.entities.users.factory.UserFactory;
import main.entities.users.types.Reporter;

/**
 * Defines the manager factory.
 * Used to implement the FACTORY design pattern.
 */
public class ReporterFactory extends UserFactory<Reporter> {
    public ReporterFactory(final UserInput userInput, final Workflow workflow) {
        super(userInput, workflow);
    }

    /**
     * Creates a reporter.
     * @return the created reporter.
     */
    @Override
    public Reporter createUser() {
        UserInput userInput = getUserInput();
        return new Reporter(
                userInput.getUsername(),
                userInput.getEmail(),
                userInput.getRole()
        );
    }
}
