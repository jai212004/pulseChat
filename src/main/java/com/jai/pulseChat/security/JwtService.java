package com.jai.pulseChat.security;

import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;

@Service
public class JwtService {
    SecretKey key;
    long expirationMs;
}
