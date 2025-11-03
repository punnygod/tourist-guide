package com.example.tourist;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class GenerateHash {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String rawPassword = "demo123"; // change this to your password
        String hash = encoder.encode(rawPassword);
        System.out.println("BCrypt Hash: " + hash);
    }
}
