package com.mdhe.mdpm.repository.identity;

import com.mdhe.mdpm.schema.identity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long>
{
    Optional<User> findUserByUsername(String username);
}
