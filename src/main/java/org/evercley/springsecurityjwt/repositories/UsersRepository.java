package org.evercley.springsecurityjwt.repositories;

import org.evercley.springsecurityjwt.entities.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsersRepository extends JpaRepository<Users, Integer> {
    Optional <Users> findByUsername(String username);
    public Boolean existsByUsername(String username);

}
