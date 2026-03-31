package com.mdhe.mdpm.service.authentication.token;


import com.mdhe.mdpm.repository.authentication.RefreshTokenRepository;
import com.mdhe.mdpm.schema.authentication.RefreshToken;
import com.mdhe.mdpm.schema.identity.User;
import com.mdhe.mdpm.security.jwt.JwtService;
import com.mdhe.mdpm.security.jwt.types.AccessClaimsV1;
import com.mdhe.mdpm.security.jwt.types.RefreshClaimsV1;
import com.mdhe.mdpm.service.authentication.token.types.TokenPair;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TokenService {
    private final RefreshTokenRepository refreshTokenRepository;
    private final JwtService jwtService;

    @Autowired
    public TokenService(RefreshTokenRepository refreshTokenRepository, JwtService jwtService){
        this.refreshTokenRepository = refreshTokenRepository;
        this.jwtService = jwtService;
    }

    public TokenPair createTokenPair(User user){
        var refreshTokenEntity = new RefreshToken();
        refreshTokenEntity.setUser(user);
        refreshTokenRepository.save(refreshTokenEntity);
        var refreshClaims = new RefreshClaimsV1(refreshTokenEntity.getId());
        var accessClaims = new AccessClaimsV1(user.getId());

        var refreshToken = jwtService.signRefreshTokenV1(refreshClaims);
        var accessToken = jwtService.signAccessTokenV1(accessClaims);
        return new TokenPair(refreshToken,accessToken);
    }
}
