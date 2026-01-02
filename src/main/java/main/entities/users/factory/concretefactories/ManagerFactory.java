package main.entities.users.factory.concretefactories;

import fileio.UserInput;
import main.entities.Workflow;
import main.entities.users.factory.UserFactory;
import main.entities.users.types.Manager;

public class ManagerFactory extends UserFactory<Manager> {
    public ManagerFactory(UserInput userInput, Workflow workflow) {
        super(userInput, workflow);
    }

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
