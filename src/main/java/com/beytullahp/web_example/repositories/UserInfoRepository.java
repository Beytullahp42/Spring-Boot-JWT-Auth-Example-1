package com.beytullahp.web_example.repositories;

import com.beytullahp.web_example.models.CustomUser;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserInfoRepository extends JpaRepository<CustomUser, Integer> {
    Optional<CustomUser> findByEmail(String email); // Use 'email' if that is the correct field for login

    Optional<CustomUser> findByUsername(String username);
}