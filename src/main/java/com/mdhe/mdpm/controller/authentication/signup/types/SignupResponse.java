package com.mdhe.mdpm.controller.authentication.signup.types;

import lombok.Getter;

public class SignupResponse {
    @Getter
    long userId;

    public SignupResponse(long userId) {
        this.userId = userId;
    }
}
