package com.example.spring_session13.repository;

import com.example.spring_session13.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Spring Data JPA sẽ tự động sinh câu query: SELECT * FROM users WHERE username = ?
    Optional<User> findByUsername(String username);
}