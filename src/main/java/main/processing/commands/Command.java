package main.processing.commands;

import lombok.Getter;
import lombok.Setter;
import main.enums.Role;
import main.processing.exceptions.BaseException;

import java.util.List;

@Setter
@Getter
public abstract class Command {
    private List<Role> allowedRoles;
    public abstract void execute() throws BaseException;
}
