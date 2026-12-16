package com.example.com3AS1.Repositories;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.com3AS1.entity.User;

public interface UserRepo extends JpaRepository<User,Long>{
    
}