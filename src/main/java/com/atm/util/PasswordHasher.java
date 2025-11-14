package com.atm.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

public class PasswordHasher {
    
    private static final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    
    public static String hashPin(String pin) {
        return passwordEncoder.encode(pin);
    }
    
    public static boolean verifyPin(String rawPin, String hashedPin) {
        return passwordEncoder.matches(rawPin, hashedPin);
    }
    
    // For your existing SHA-256 hashed pins in database
    public static boolean verifySHA256Pin(String rawPin, String hashedPin) {
        try {
            String computedHash = computeSHA256(rawPin);
            return computedHash.equals(hashedPin);
        } catch (Exception e) {
            return false;
        }
    }
    
    private static String computeSHA256(String input) {
        try {
            java.security.MessageDigest digest = java.security.MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(input.getBytes("UTF-8"));
            StringBuilder hexString = new StringBuilder();
            
            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            
            return hexString.toString();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}