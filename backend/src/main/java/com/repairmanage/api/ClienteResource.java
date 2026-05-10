package com.repairmanage.api;

import com.repairmanage.domain.entity.Cliente;
import com.repairmanage.dto.ClienteRequest;
import com.repairmanage.dto.ClienteResponse;
import com.repairmanage.repository.ClienteRepository;

import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/clientes")
@RolesAllowed({"ADMIN", "TECNICO", "VENDEDOR"})
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ClienteResource {

    @Inject
    ClienteRepository clienteRepository;

    @GET
    public List<ClienteResponse> listar() {
        return clienteRepository.listAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @POST
    @Transactional
    public ClienteResponse crear(@Valid ClienteRequest request) {

        Cliente cliente = new Cliente();

        cliente.setNombre(request.nombre);
        cliente.setTelefono(request.telefono);
        cliente.setEmail(request.email);
        cliente.setDocumento(request.documento);

        clienteRepository.persist(cliente);

        return toResponse(cliente);
    }

    private ClienteResponse toResponse(Cliente cliente) {

        ClienteResponse response = new ClienteResponse();

        response.id = cliente.getId();
        response.nombre = cliente.getNombre();
        response.telefono = cliente.getTelefono();
        response.email = cliente.getEmail();
        response.documento = cliente.getDocumento();

        return response;
    }
}