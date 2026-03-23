package com.henrique.dev.user_api.service;

import com.henrique.dev.user_api.model.User;
import com.henrique.dev.user_api.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
        public User salvar(User user) {return userRepository.save(user);}
    public List<User> listar() {
        return userRepository.findAll();
    }

}

