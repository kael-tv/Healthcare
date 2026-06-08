package com.example.patients.repository;

import com.example.patients.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
// JpaRepository provides built-in CRUD methods such as:
// save(), findById(), findAll(), deleteById(), and existsById()
public interface UserRepository extends JpaRepository<User, Long> {

        //Query Methods:
        Optional<User> findByUserName(String userName);
        boolean existsByEmail(String email);

}
