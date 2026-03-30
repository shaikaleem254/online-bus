package com.quantum.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.quantum.entity.User;
import com.quantum.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    public void register(User user) {
        repo.save(user);
    }

    public User login(String email, String password) {
        return repo.findByEmailAndPassword(email, password);
    }
}