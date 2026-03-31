package com.mdhe.mdpm.security.jwt.types;


import lombok.Getter;
import lombok.Setter;

public class AccessClaimsV1 {
    @Getter
    @Setter
    private Long userId;
    @Getter
    private final int version = 1;
    @Getter
    private final String tokenType = "ACCESS";

    public AccessClaimsV1(Long userId){
        this.userId = userId;
    }
}
