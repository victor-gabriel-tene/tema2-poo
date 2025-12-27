package main.entities.users.factories;

import fileio.UserInput;
import main.entities.Workflow;
import main.entities.users.User;
import main.entities.users.UserFactory;
import main.entities.users.types.Developer;

public class DeveloperFactory extends UserFactory<Developer> {
    public DeveloperFactory(UserInput userInput, Workflow workflow) {
        super(userInput, workflow);
    }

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
