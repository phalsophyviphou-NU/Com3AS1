package com.example.com3AS1.Services;

import java.util.Map;

import org.springframework.stereotype.Service;
import com.example.com3AS1.Repositories.UserRepo;
import com.example.com3AS1.entity.User;

@Service
public class UserService {
    private final UserRepo userRepo;

    public UserService(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    public String signup(User user) {
        userRepo.save(user);
        return "User created successfully";
    }
    public User signup(Map<String, Object> request){
        User user = new User(
            request.get("username").toString(),
            request.get("email").toString(),
            request.get("password").toString()
        );
        userRepo.save(user);
        return user;
    }
}
