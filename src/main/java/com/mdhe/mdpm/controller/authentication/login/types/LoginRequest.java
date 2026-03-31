package com.mdhe.mdpm.controller.authentication.login.types;

import lombok.Getter;

public class LoginRequest {
    @Getter private String username;
    @Getter private String password;
}
