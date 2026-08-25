package com.vitcco.user_register.infrastructure.repository;

import com.vitcco.user_register.infrastructure.entities.User;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer> {

   Optional<User> findByEmail(String email);

   @Transactional
   void deleteByEmail(String email);


}
