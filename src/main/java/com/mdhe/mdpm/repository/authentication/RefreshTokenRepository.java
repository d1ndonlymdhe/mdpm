package com.mdhe.mdpm.repository.authentication;
import com.mdhe.mdpm.schema.authentication.RefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;


public interface RefreshTokenRepository extends JpaRepository<RefreshToken,Long> {
}
