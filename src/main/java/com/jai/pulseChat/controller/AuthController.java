package com.jai.pulseChat.controller;

import com.jai.pulseChat.dto.LoginRequest;
import com.jai.pulseChat.dto.LoginResponse;
import com.jai.pulseChat.dto.SignupRequest;
import com.jai.pulseChat.dto.UserResponse;
import com.jai.pulseChat.model.User;
import com.jai.pulseChat.security.JwtService;
import com.jai.pulseChat.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserService userService;
    private final JwtService jwtService;

    public AuthController(UserService userService, JwtService jwtService) {
        this.userService = userService;
        this.jwtService = jwtService;
    }

    @PostMapping("/signup")
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse signup(@RequestBody @Valid SignupRequest signupRequest){
        User user = userService.signup(signupRequest);
        UserResponse userResponse = new UserResponse(user.getId() , user.getUsername() , user.getEmail() , user.getCreatedAt());
        return userResponse;
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody @Valid LoginRequest loginRequest){
        User user = userService.login(loginRequest);
        UserResponse userResponse = new UserResponse(user.getId() , user.getUsername() , user.getEmail() , user.getCreatedAt());
        String token = jwtService.generateToken(loginRequest.email());
        return new LoginResponse(token , userResponse);
    }
}
