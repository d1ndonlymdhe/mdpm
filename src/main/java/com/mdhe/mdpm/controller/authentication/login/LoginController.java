package com.mdhe.mdpm.controller.authentication.login;


import com.mdhe.mdpm.controller.authentication.login.types.LoginRequest;
import com.mdhe.mdpm.controller.authentication.login.types.LoginResponse;
import com.mdhe.mdpm.service.authentication.login.LoginService;
import com.mdhe.mdpm.service.authentication.login.types.UserDoesNotExistException;
import com.mdhe.mdpm.service.authentication.login.types.WrongPasswordException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
@RequestMapping("/auth")
public class LoginController {
    private final LoginService loginService;

    @Autowired
    public LoginController(LoginService loginService){
        this.loginService = loginService;
    }

    @PostMapping("/login")
    public LoginResponse loginResponse(@RequestBody LoginRequest loginRequest) throws UserDoesNotExistException, WrongPasswordException {
        var username = loginRequest.getUsername();
        var password = loginRequest.getPassword();
        var tokenPair = loginService.login(username,password);
        return new LoginResponse(tokenPair.refreshToken(),tokenPair.accessToken());
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String ExceptionHandler(Exception e){
        return e.getMessage();
    }
}
