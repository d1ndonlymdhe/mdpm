package com.mdhe.mdpm.service.authentication.signup;

import com.mdhe.mdpm.repository.identity.UserRepository;
import com.mdhe.mdpm.schema.identity.User;
import com.mdhe.mdpm.controller.authentication.signup.types.SignupRequest;
import com.mdhe.mdpm.service.authentication.signup.types.UserAlreadyExistsException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class SignupService {

    private final UserRepository userRepo;

    @Autowired
    public SignupService(UserRepository userRepository){
        this.userRepo = userRepository;
    }

    public User signup(SignupRequest signupRequest) throws UserAlreadyExistsException {
        var username = signupRequest.getUsername();
        var password = signupRequest.getPassword();
        var existingUser = this.userRepo.findUserByUsername(signupRequest.getUsername());
        if (existingUser.isPresent()){
            throw new UserAlreadyExistsException(username);
        }else{
            var newUser = new User();
            newUser.setUsername(username);
            var securePassword = (new BCryptPasswordEncoder()).encode(password);
            newUser.setPassword(securePassword);
            return userRepo.save(newUser);
        }
    }
}
