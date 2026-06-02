package org.example.session15_b5.controller;

import org.example.session15_b5.model.dto.AuthRequest;
import org.example.session15_b5.model.response.AuthResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final PasswordEncoder passwordEncoder;
    private Map<String, String> users = new HashMap<>();
    public AuthController(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody AuthRequest authRequest) {
        if(users.containsKey(authRequest.getUsername())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new AuthResponse("Username đã tồn tại"));
        }
        String encodedPassword = passwordEncoder.encode(authRequest.getPassword());
        users.put(authRequest.getUsername(), encodedPassword);
        return ResponseEntity.status(HttpStatus.CREATED).body(new AuthResponse("Đăng nhập thành công"));
    }
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest authRequest) {
        String storedPassword = users.get(authRequest.getUsername());
        if(storedPassword == null || !passwordEncoder.matches(authRequest.getPassword(), storedPassword)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new AuthResponse("Tên đăng nhập hoặc mật khẩu không đúng"));
        }
        return ResponseEntity.ok(new AuthResponse("Đăng nhập thành công"));
    }
}
