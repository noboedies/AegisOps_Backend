package com.tausif.repository;

import com.tausif.entities.User;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User, Long> {
    User findByEmail(@Email @NotBlank String email);

    User findByUsername(String email);
}
