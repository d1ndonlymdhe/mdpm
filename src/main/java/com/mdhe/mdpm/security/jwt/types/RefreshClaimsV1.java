package com.mdhe.mdpm.security.jwt.types;


import lombok.Getter;
import lombok.Setter;

public class RefreshClaimsV1 {
    @Getter
    @Setter
    private Long tokenId;
    @Getter
    private final int version = 1;
    @Getter
    private final String tokenType = "REFRESH";

    public RefreshClaimsV1(Long tokenId){
        this.tokenId = tokenId;
    }
}
