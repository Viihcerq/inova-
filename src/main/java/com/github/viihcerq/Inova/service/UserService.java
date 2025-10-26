package com.github.viihcerq.Inova.service;

import com.github.viihcerq.Inova.model.User;
import com.github.viihcerq.Inova.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User createUser(User user) {
        return userRepository.save(user);
    }

    public User findById(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado com o ID: " + userId));
    }

    public List<User> listAll() {
        return userRepository.findAll();
    }
}
