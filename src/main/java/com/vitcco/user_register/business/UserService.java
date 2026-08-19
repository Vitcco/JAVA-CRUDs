package com.vitcco.user_register.business;

import com.vitcco.user_register.infrastructure.entities.User;
import com.vitcco.user_register.infrastructure.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service

public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void salvarUser(User user){
        userRepository.saveAndFlush(user);
    }

    public User searchUserByEmail(String email){

        return repository.findByEmail(email).orElseThrow(
                () -> new RuntimeException("Email not found")
        );
    }

}
