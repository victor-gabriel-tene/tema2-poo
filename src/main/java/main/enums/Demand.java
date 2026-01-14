package main.enums;

import lombok.Getter;

@Getter
public enum Demand {
    LOW(1),
    MEDIUM(3),
    HIGH(6),
    VERY_HIGH(10);

    private final int value;

    Demand(final int value) {
        this.value = value;
    }
}
