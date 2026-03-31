package com.mdhe.mdpm.security.jwt;

import com.mdhe.mdpm.security.jwt.types.AccessClaimsV1;
import com.mdhe.mdpm.security.jwt.types.RefreshClaimsV1;
import io.jsonwebtoken.Jwts;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HexFormat;
import java.util.Objects;


@Service
public class JwtService {

    private final SecretKey ACCESS_SECRET_KEY;
    private final SecretKey REFRESH_SECRET_KEY;


    public JwtService(@Value("${JWT_ACCESS_SECRET}") String accessSecret,
                      @Value("${JWT_REFRESH_SECRET}") String refreshSecret){
        this.ACCESS_SECRET_KEY = new SecretKeySpec(accessSecret.getBytes(StandardCharsets.UTF_8), "HMacSha512");
        this. REFRESH_SECRET_KEY = new SecretKeySpec(refreshSecret.getBytes(StandardCharsets.UTF_8), "HMacSha512");
    }

    public String signAccessTokenV1(AccessClaimsV1 accessClaimsV1) {
        return Jwts.builder()
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60))
                .signWith(ACCESS_SECRET_KEY)
                .claim("claims", accessClaimsV1)
                .compact();
    }

    public String signRefreshTokenV1(RefreshClaimsV1 refreshClaimsV1) {
        return Jwts.builder()
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 30))
                .signWith(REFRESH_SECRET_KEY)
                .claim("claims", refreshClaimsV1)
                .compact();
    }

    public AccessClaimsV1 readAccessClaimsV1(String accessToken) {
        var parser = Jwts.parser().verifyWith(ACCESS_SECRET_KEY).build();
        return (AccessClaimsV1) parser.parseSignedClaims(accessToken);
    }

    public RefreshClaimsV1 readRefreshClaimsV1(String accessToken) {
        var parser = Jwts.parser().verifyWith(REFRESH_SECRET_KEY).build();
        return (RefreshClaimsV1) parser.parseSignedClaims(accessToken);
    }

    public boolean verifyAccessClaimsV1(AccessClaimsV1 accessClaimsV1) {
        var userId = accessClaimsV1.getUserId();
        var version = accessClaimsV1.getVersion();
        var tokenType = accessClaimsV1.getTokenType();
        return userId != null && version == 1 && Objects.equals(tokenType, "ACCESS");
    }

    public boolean verifyRefreshClaimsV1(RefreshClaimsV1 refreshClaimsV1) {
        var tokenId = refreshClaimsV1.getTokenId();
        var version = refreshClaimsV1.getVersion();
        var tokenType = refreshClaimsV1.getTokenType();
        return tokenId != null && version == 1 && Objects.equals(tokenType, "REFRESH");
    }

}
