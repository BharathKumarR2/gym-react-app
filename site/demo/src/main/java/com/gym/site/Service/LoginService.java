package com.gym.site.Service;

import com.gym.site.Database.User;
import com.gym.site.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class LoginService {

    @Autowired
    UserRepo repo;

    public LoginService(UserRepo repo) {
        this.repo = repo;
    }

    public Boolean loginAuth(String email, String password) {
        return repo.findByEmailAndPassword(email, password).isPresent();
    }


}