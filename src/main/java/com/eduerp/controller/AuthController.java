package com.eduerp.controller;

import com.eduerp.dto.AuthDto;
import com.eduerp.model.User;
import com.eduerp.repository.UserRepository;
import com.eduerp.security.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;

    // POST /api/auth/register
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody AuthDto.RegisterRequest req) {
        if (userRepository.existsByEmail(req.getEmail()))
            return ResponseEntity.badRequest().body(Map.of("message", "Email already registered"));

        User user = User.builder()
                .name(req.getName())
                .email(req.getEmail())
                .password(passwordEncoder.encode(req.getPassword()))
                .role(User.Role.valueOf(req.getRole().toUpperCase()))
                .department(req.getDepartment())
                .phone(req.getPhone())
                .isActive(true)
                .build();

        userRepository.save(user);
        String token = jwtUtils.generateToken(user.getEmail());
        return ResponseEntity.ok(new AuthDto.AuthResponse(user, token));
    }

    // POST /api/auth/login
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthDto.LoginRequest req) {
        return userRepository.findByEmail(req.getEmail())
                .map(user -> {
                    if (!passwordEncoder.matches(req.getPassword(), user.getPassword()))
                        return ResponseEntity.status(401).body(Map.of("message", "Invalid credentials"));

                    if (!user.getRole().name().equalsIgnoreCase(req.getRole()))
                        return ResponseEntity.status(401).body(Map.of("message", "Role mismatch"));

                    if (!user.isActive())
                        return ResponseEntity.status(403).body(Map.of("message", "Account deactivated"));

                    String token = jwtUtils.generateToken(user.getEmail());
                    return ResponseEntity.ok(new AuthDto.AuthResponse(user, token));
                })
                .orElse(ResponseEntity.status(401).body(Map.of("message", "User not found")));
    }

    // GET /api/auth/me
    @GetMapping("/me")
    public ResponseEntity<?> me(@org.springframework.security.core.annotation.AuthenticationPrincipal User user) {
        return ResponseEntity.ok(user);
    }

    // POST /api/auth/forgot-password
    @PostMapping("/forgot-password")
    public ResponseEntity<?> forgotPassword(@RequestBody AuthDto.ForgotPasswordRequest req) {
        boolean exists = userRepository.existsByEmail(req.getEmail());
        if (!exists)
            return ResponseEntity.status(404).body(Map.of("message", "Email not found"));
        // In production: send OTP via email
        return ResponseEntity.ok(Map.of("message", "OTP sent to your email", "otp", "123456"));
    }

    // POST /api/auth/reset-password
    @PostMapping("/reset-password")
    public ResponseEntity<?> resetPassword(@RequestBody AuthDto.ResetPasswordRequest req) {
        return userRepository.findByEmail(req.getEmail())
                .map(user -> {
                    user.setPassword(passwordEncoder.encode(req.getNewPassword()));
                    userRepository.save(user);
                    return ResponseEntity.ok(Map.of("message", "Password reset successfully"));
                })
                .orElse(ResponseEntity.status(404).body(Map.of("message", "User not found")));
    }
}
