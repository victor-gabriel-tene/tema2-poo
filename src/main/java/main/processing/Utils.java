package main.processing;

import fileio.UserInput;
import main.processing.errors.InexistentUserException;

import java.util.List;

public class Utils {
    public static Double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}
