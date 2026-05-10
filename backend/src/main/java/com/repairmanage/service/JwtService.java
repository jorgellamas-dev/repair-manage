package com.repairmanage.service;

import com.repairmanage.domain.entity.Usuario;
import io.smallrye.jwt.build.Jwt;
import jakarta.enterprise.context.ApplicationScoped;

import java.time.Duration;
import java.util.Set;

@ApplicationScoped
public class JwtService {

    public String generarToken(Usuario usuario) {
        return Jwt.issuer("repair-manage")
                .subject(usuario.getEmail())
                .groups(Set.of(usuario.getRol().name()))
                .claim("usuarioId", usuario.getId())
                .claim("nombre", usuario.getNombre())
                .expiresIn(Duration.ofHours(8))
                .sign();
    }
}