package com.repairmanage.service;

import at.favre.lib.crypto.bcrypt.BCrypt;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class PasswordService {

    public String hash(String password) {
        return BCrypt.withDefaults()
                .hashToString(12, password.toCharArray());
    }

    public boolean verificar(String password, String hash) {
        return BCrypt.verifyer()
                .verify(password.toCharArray(), hash)
                .verified;
    }
}