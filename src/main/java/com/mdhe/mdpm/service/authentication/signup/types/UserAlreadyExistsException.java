package com.mdhe.mdpm.service.authentication.signup.types;

public class UserAlreadyExistsException extends Exception {
    public UserAlreadyExistsException(String username) {
        super(username + " user already exists");
    }
}
