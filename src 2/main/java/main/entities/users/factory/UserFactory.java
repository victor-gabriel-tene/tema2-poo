package main.entities.users.factory;

import fileio.UserInput;
import lombok.Getter;
import main.entities.Workflow;
import main.entities.users.User;

/**
 * Defines the user factory.
 * Used to implement the FACTORY design pattern.
 * @param <T> the user factory type.
 */
@Getter
public abstract class UserFactory<T extends User> {
    private final UserInput userInput;
    private final Workflow workflow;

    public UserFactory(final UserInput userInput, final Workflow workflow) {
        this.userInput = userInput;
        this.workflow = workflow;
    }

    /**
     * Creates a user considering the factory type.
     * @return the created user.
     */
    public abstract T createUser();
}
