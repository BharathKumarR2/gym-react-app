package com.gym.site.Controller;

import com.gym.site.Service.RegisterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = {"http://localhost:5173"})
public class Register {

    record RegisterReq(String name, String email, long phNumber,
                       String password, LocalDate dob) {}

    @Autowired
    RegisterService service;

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterReq req) {
        service.addUser(req.name(), req.email(), req.phNumber(),
                req.password(), req.dob());
        return ResponseEntity.ok("Registered successfully");
    }
}