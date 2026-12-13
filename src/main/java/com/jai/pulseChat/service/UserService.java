package com.jai.pulseChat.service;

import com.jai.pulseChat.dto.LoginRequest;
import com.jai.pulseChat.dto.SignupRequest;
import com.jai.pulseChat.model.User;
import com.jai.pulseChat.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User signup(SignupRequest signupRequest){
        String email = signupRequest.email();
        String username = signupRequest.username();
        String password = signupRequest.password();
        if(userRepository.existsByEmail(email)){
            throw new ResponseStatusException(HttpStatus.CONFLICT , "Email already in use");
        }
        if(userRepository.existsByUsername(username)){
            throw new ResponseStatusException(HttpStatus.CONFLICT , "Username already in use");
        }
            User user = new User(username , email , passwordEncoder.encode(password));
            user.setCreatedAt(Instant.now());
        return userRepository.save(user);
    }

    public User login(LoginRequest loginRequest){
        Optional<User> user = userRepository.findByEmail(loginRequest.email());
        if(user.isPresent()){
            if(passwordEncoder.matches(loginRequest.password() , user.get().getPasswordHash())){
                return user.get();
            }else{
                throw new ResponseStatusException(HttpStatus.UNAUTHORIZED , "Invalid email or password");
            }
        }else{
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED , "Invalid email or password");
        }
    }
}
