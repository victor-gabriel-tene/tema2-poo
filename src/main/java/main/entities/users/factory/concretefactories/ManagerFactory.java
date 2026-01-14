package main.entities.users.factory.concretefactories;

import fileio.UserInput;
import main.entities.Workflow;
import main.entities.users.factory.UserFactory;
import main.entities.users.types.Manager;

/**
 * Defines the manager factory.
 * Used to implement the FACTORY design pattern.
 */
public class ManagerFactory extends UserFactory<Manager> {
    public ManagerFactory(final UserInput userInput, final Workflow workflow) {
        super(userInput, workflow);
    }

    /**
     * Creates a manager.
     * @return the created manager.
     */
    @Override
    public Manager createUser() {
        UserInput userInput = getUserInput();
        return new Manager(
                userInput.getUsername(),
                userInput.getEmail(),
                userInput.getRole(),
                userInput.getHireDate(),
                userInput.getSubordinates()
        );
    }
}
