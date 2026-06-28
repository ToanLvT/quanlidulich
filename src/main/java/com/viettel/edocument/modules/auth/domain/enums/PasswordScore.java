package com.viettel.edocument.modules.auth.domain.enums;

import lombok.Getter;

@Getter
public enum PasswordScore {
    Blank(0),
    VeryWeak(1),
    Weak(2),
    Medium(3),
    Strong(4);

    private final int level;

    PasswordScore(int level) {
        this.level = level;
    }
}

