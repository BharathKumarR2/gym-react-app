package com.gym.site.Controller;
import com.gym.site.Service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = {"http://localhost:5173"})

public class Login {
    @Autowired
    private LoginService loginService;
    record Loginreq(String email, String password) {
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody Loginreq req) {
        if (loginService.loginAuth(req.email(), req.password())) {
            return ResponseEntity.ok("Login success");
        }
        return ResponseEntity.ok("Invalid email or password");
    }
}
