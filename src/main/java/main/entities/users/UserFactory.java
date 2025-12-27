package main.entities.users;

import fileio.UserInput;
import lombok.Getter;
import main.entities.Workflow;

@Getter
public abstract class UserFactory<T extends User> {
    private final UserInput userInput;
    private final Workflow workflow;

    public UserFactory(UserInput userInput,  Workflow workflow) {
        this.userInput = userInput;
        this.workflow = workflow;
    }

    public abstract T createUser();
}
