package com.mdhe.mdpm.service.authentication.login;

import com.mdhe.mdpm.service.authentication.token.TokenService;
import com.mdhe.mdpm.service.authentication.token.types.TokenPair;
import com.mdhe.mdpm.repository.identity.UserRepository;
import com.mdhe.mdpm.service.authentication.login.types.UserDoesNotExistException;
import com.mdhe.mdpm.service.authentication.login.types.WrongPasswordException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class LoginService {
    private final UserRepository userRepository;
    private final TokenService tokenService;

    @Autowired
    public LoginService(UserRepository userRepository, TokenService tokenService) {
        this.userRepository = userRepository;
        this.tokenService = tokenService;
    }

    public TokenPair login(String username, String password) throws UserDoesNotExistException, WrongPasswordException
    {
        var userOption = userRepository.findUserByUsername(username);
        if (userOption.isEmpty()) {
            throw new UserDoesNotExistException(username);
        }
        var user = userOption.get();
        var securePassword = (new BCryptPasswordEncoder()).encode(password);
        if (Objects.equals(user.getPassword(), securePassword)){
            throw new WrongPasswordException();
        }
        return tokenService.createTokenPair(user);
    }
}
