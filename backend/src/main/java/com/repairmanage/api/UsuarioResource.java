package com.repairmanage.api;

import com.repairmanage.domain.entity.Usuario;
import com.repairmanage.dto.UsuarioRequest;
import com.repairmanage.dto.UsuarioResponse;
import com.repairmanage.repository.UsuarioRepository;
import com.repairmanage.service.PasswordService;

import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/usuarios")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class UsuarioResource {

    @Inject
    UsuarioRepository usuarioRepository;

    @Inject
    PasswordService passwordService;

    @POST
    @Transactional
    public UsuarioResponse crear(@Valid UsuarioRequest request) {

        if (usuarioRepository.findByEmail(request.email).isPresent()) {
            throw new BadRequestException("Ya existe un usuario con ese email");
        }

        Usuario usuario = new Usuario();
        usuario.setNombre(request.nombre);
        usuario.setEmail(request.email.toLowerCase());
        usuario.setPasswordHash(passwordService.hash(request.password));
        usuario.setRol(request.rol);

        usuarioRepository.persist(usuario);

        return toResponse(usuario);
    }

    @GET
    public List<UsuarioResponse> listar() {
        return usuarioRepository.listAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private UsuarioResponse toResponse(Usuario usuario) {
        UsuarioResponse response = new UsuarioResponse();
        response.id = usuario.getId();
        response.nombre = usuario.getNombre();
        response.email = usuario.getEmail();
        response.rol = usuario.getRol().name();
        return response;
    }
}