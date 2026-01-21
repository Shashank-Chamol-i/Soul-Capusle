package com.backend.SoulApp.service;

import com.backend.SoulApp.model.User;
import com.backend.SoulApp.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;
    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }
    public String userRegister(User user){
        if(userRepository.findByUsername(user.getUsername()).isPresent()){
            return "Username Already Exist ! ";
        }
        if(userRepository.findByEmail(user.getEmail()).isPresent()){
            return "Email Already Exist ! ";
        }
        userRepository.save(user);
        return "User Registered Successfully ! ";
    }

    public String userLogin(String loginId , String password){
        Optional<User> user = userRepository.loginWithUsernameOrEmail(loginId, password);
        return user.isPresent() ? "Login Successfully" : "Incorrect LoginId or Password  ";

    }
}
