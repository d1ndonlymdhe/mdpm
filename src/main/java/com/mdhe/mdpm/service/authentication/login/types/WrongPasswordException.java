package com.mdhe.mdpm.service.authentication.login.types;

public class WrongPasswordException extends Exception {
    public WrongPasswordException() {
        super("wrong password provided");
    }
}
