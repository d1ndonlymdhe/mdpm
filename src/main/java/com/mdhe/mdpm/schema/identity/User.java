package com.mdhe.mdpm.schema.identity;


import com.mdhe.mdpm.schema.authentication.RefreshToken;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Getter
    private Long id;

    @Column(unique = true, nullable = false)
    @Getter @Setter
    private String username;

    @Column(nullable = false)
    @Getter @Setter
    private String password;

    @OneToMany(fetch = FetchType.LAZY,mappedBy = "user")
    @Getter private List<RefreshToken> RefreshTokens;
}
