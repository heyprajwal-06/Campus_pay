package com.campus.campus.finance.controller;

import com.campus.campus.finance.dto.AuthRequest;
import com.campus.campus.finance.dto.AuthResponse;
import com.campus.campus.finance.entity.User;
import com.campus.campus.finance.security.JwtUtil;
import com.campus.campus.finance.service.UserService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    public AuthController(UserService userService,
                          AuthenticationManager authenticationManager,
                          JwtUtil jwtUtil) {
        this.userService = userService;
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
    }

    /**
     * POST /auth/register
     * Open to all — creates a user (password is BCrypt-hashed), returns JWT.
     * Role is accepted freely for now to simplify testing.
     */
    @PostMapping("/register")
    public AuthResponse register(@RequestBody AuthRequest request) {
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(request.getPassword()); // hashing happens in UserService
        user.setRole(request.getRole() != null ? request.getRole() : User.Role.STUDENT);

        User savedUser = userService.saveUser(user);
        String token = jwtUtil.generateToken(savedUser.getUsername(), savedUser.getRole().name());
        return new AuthResponse(token, savedUser.getUsername(), savedUser.getRole().name());
    }

    /**
     * POST /auth/login
     * Validates credentials via AuthenticationManager (uses BCrypt under the hood), returns JWT.
     */
    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        User user = userService.findByUsername(request.getUsername());
        String token = jwtUtil.generateToken(user.getUsername(), user.getRole().name());
        return new AuthResponse(token, user.getUsername(), user.getRole().name());
    }
}
