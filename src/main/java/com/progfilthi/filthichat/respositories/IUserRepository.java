package com.progfilthi.filthichat.respositories;

import com.progfilthi.filthichat.models.entities.User;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface IUserRepository extends JpaRepository<User, UUID> {
    boolean existsByEmailOrUsername(String email, String username);

    boolean existByEmail( String email);

    Optional<User> findByEmail(String email);
}
