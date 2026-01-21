package com.backend.SoulApp.controller;

import com.backend.SoulApp.model.User;
import com.backend.SoulApp.repository.UserRepository;
import com.backend.SoulApp.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/auth")
public class AuthController {
    private final UserService userService;
    private final UserRepository userRepository;
    public AuthController(UserService userService , UserRepository userRepository){
        this.userService = userService;
        this.userRepository = userRepository;
    }
    @GetMapping("/users")
    public List<User> getAllUsers(){
        return userRepository.findAll();
    }
    @PostMapping("/register")
    public Map<String , String>registerUser(@RequestBody User user){
        String response = userService.userRegister(user);
        return Map.of("message" , response);
    }

    @PostMapping("/login")
    public Map<String , String >loginUser(@RequestBody Map<String ,String> loginData){
        String loginId = loginData.get("username");
        String password = loginData.get("password");
        String response = userService.userLogin(loginId,password);
        return Map.of("message" , response);
    }
}
