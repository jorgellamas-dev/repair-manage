package com.repairmanage.api;

import com.repairmanage.domain.entity.Usuario;
import com.repairmanage.dto.LoginRequest;
import com.repairmanage.dto.LoginResponse;
import com.repairmanage.repository.UsuarioRepository;
import com.repairmanage.service.JwtService;
import com.repairmanage.service.PasswordService;

import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import com.repairmanage.dto.MeResponse;
import org.eclipse.microprofile.jwt.JsonWebToken;

@Path("/auth")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AuthResource {

    @Inject
    UsuarioRepository usuarioRepository;

    @Inject
    PasswordService passwordService;

    @Inject
    JwtService jwtService;

    @Inject
    JsonWebToken jwt;

    @POST
    @Path("/login")
    public LoginResponse login(@Valid LoginRequest request) {

        Usuario usuario = usuarioRepository.findByEmail(request.email)
                .orElseThrow(() -> new NotAuthorizedException("Credenciales inválidas"));

        if (!Boolean.TRUE.equals(usuario.getActivo())) {
            throw new NotAuthorizedException("Usuario inactivo");
        }

        if (!passwordService.verificar(request.password, usuario.getPasswordHash())) {
            throw new NotAuthorizedException("Credenciales inválidas");
        }

        LoginResponse response = new LoginResponse();
        response.token = jwtService.generarToken(usuario);
        response.usuarioId = usuario.getId();
        response.nombre = usuario.getNombre();
        response.email = usuario.getEmail();
        response.rol = usuario.getRol().name();

        return response;
    }

    @GET
    @Path("/me")
    @jakarta.annotation.security.RolesAllowed({"ADMIN", "TECNICO", "VENDEDOR", "CAJA"})
    public MeResponse me() {
        MeResponse response = new MeResponse();

        response.email = jwt.getSubject();
        response.nombre = jwt.getClaim("nombre");
        response.usuarioId = Long.valueOf(jwt.getClaim("usuarioId").toString());
        response.rol = jwt.getGroups().stream().findFirst().orElse(null);

        return response;
    }
}