package main.entities.users.factory.concretefactories;

import fileio.UserInput;
import main.entities.Workflow;
import main.entities.users.factory.UserFactory;
import main.entities.users.types.Developer;

/**
 * Defines the developer factory.
 * Used to implement the FACTORY design pattern.
 */
public class DeveloperFactory extends UserFactory<Developer> {
    public DeveloperFactory(final UserInput userInput, final Workflow workflow) {
        super(userInput, workflow);
    }

    /**
     * Creates a developer.
     * @return the created developer.
     */
    @Override
    public Developer createUser() {
        UserInput userInput = getUserInput();
        return new Developer(
                userInput.getUsername(),
                userInput.getEmail(),
                userInput.getRole(),
                userInput.getHireDate(),
                userInput.getExpertiseArea(),
                userInput.getSeniority()
        );
    }
}
