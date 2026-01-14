package main.enums;

import lombok.Getter;

@Getter
public enum Impact {
    S(1),
    M(3),
    L(6),
    XL(10);

    private final int value;

    Impact(final int value) {
        this.value = value;
    }
}
