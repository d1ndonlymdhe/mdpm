package com.mdhe.mdpm.controller.authentication.signup;

import com.mdhe.mdpm.controller.authentication.signup.types.SignupRequest;
import com.mdhe.mdpm.controller.authentication.signup.types.SignupResponse;
import com.mdhe.mdpm.service.authentication.signup.SignupService;
import com.mdhe.mdpm.service.authentication.signup.types.UserAlreadyExistsException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RestControllerAdvice
@RequestMapping("/auth")
public class SignupController {
    private final SignupService signupService;

    @Autowired
    public SignupController(SignupService signupService) {
        this.signupService = signupService;
    }

    @PostMapping("/signup")
    public SignupResponse signup(@RequestBody SignupRequest signupRequest) throws UserAlreadyExistsException {
        var user = signupService.signup(signupRequest);
        return new SignupResponse(user.getId());
    }

    @ExceptionHandler(UserAlreadyExistsException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String UserAlreadyExistsHandler(UserAlreadyExistsException ex) {
        return ex.getMessage();
    }

}