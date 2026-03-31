package com.mdhe.mdpm.service.authentication.login.types;

public class UserDoesNotExistException extends Exception {
    public UserDoesNotExistException(String username) {
        super(username + " user doesn't exist");
    }
}
