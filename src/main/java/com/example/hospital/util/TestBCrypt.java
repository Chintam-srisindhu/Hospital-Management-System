package com.example.hospital.util;

import org.mindrot.jbcrypt.BCrypt;

public class TestBCrypt {
    public static void main(String[] args) {
        String plain = "admin123";
        String dbHash = "$2a$12$D4G5f18o7aMMfwasBlxISeKq7qYb3oEazs0k4U3wq7K4Vj4r3eG6"; // the hash from your DB

        System.out.println("Plain: " + plain);
        System.out.println("DB hash: " + dbHash);

        boolean ok = BCrypt.checkpw(plain, dbHash);
        System.out.println("BCrypt.checkpw result: " + ok);

        // Also generate a fresh hash using the same library:
        String newHash = BCrypt.hashpw(plain, BCrypt.gensalt(12));
        System.out.println("New hash (generated now): " + newHash);
        System.out.println("Check new hash: " + BCrypt.checkpw(plain, newHash));
    }
}

