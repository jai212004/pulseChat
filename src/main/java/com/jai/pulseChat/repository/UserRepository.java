package com.jai.pulseChat.repository;

import com.jai.pulseChat.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface UserRepository extends MongoRepository<User, String> {
    /*
    findByUsername(String username), returning Optional<User>
findByEmail(String email), returning Optional<User>
existsByUsername(String username), returning boolean
existsByEmail(String email), returning boolean
     */
    public Optional<User> findByUsername(String username);
    public Optional<User> findByEmail(String email);
    public Boolean existsByUsername(String username);
    public Boolean existsByEmail(String email);
}
