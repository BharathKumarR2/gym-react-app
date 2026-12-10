package com.gym.site.Service;

import com.gym.site.Database.User;
import com.gym.site.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;

@Service
public class RegisterService {

    @Autowired
    UserRepo repo;

    public RegisterService(UserRepo repo) {
        this.repo = repo;
    }

    public void addUser(String name, String email, long phNumber,
                        String password, LocalDate dob) {
        repo.save(new User(name, email, phNumber, password, dob));
    }


}