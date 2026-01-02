package main.entities.users.factory.concretefactories;

import fileio.UserInput;
import main.entities.Workflow;
import main.entities.users.factory.UserFactory;
import main.entities.users.types.Reporter;

public class ReporterFactory extends UserFactory<Reporter> {
    public ReporterFactory(UserInput userInput, Workflow workflow) {
        super(userInput, workflow);
    }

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
