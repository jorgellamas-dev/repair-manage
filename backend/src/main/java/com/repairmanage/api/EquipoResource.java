package com.repairmanage.api;

import com.repairmanage.domain.entity.Cliente;
import com.repairmanage.domain.entity.Equipo;
import com.repairmanage.dto.EquipoRequest;
import com.repairmanage.dto.EquipoResponse;
import com.repairmanage.repository.ClienteRepository;
import com.repairmanage.repository.EquipoRepository;

import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

@Path("/equipos")
@RolesAllowed({"ADMIN", "TECNICO"})
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class EquipoResource {

    @Inject
    EquipoRepository equipoRepository;

    @Inject
    ClienteRepository clienteRepository;

    @GET
    public List<EquipoResponse> listar() {
        return equipoRepository.listAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @POST
    @Transactional
    public EquipoResponse crear(@Valid EquipoRequest request) {

        Cliente cliente = clienteRepository.findById(request.clienteId);

        if (cliente == null) {
            throw new NotFoundException("Cliente no encontrado: " + request.clienteId);
        }

        Equipo equipo = new Equipo();
        equipo.setCliente(cliente);
        equipo.setMarca(request.marca);
        equipo.setModelo(request.modelo);
        equipo.setImei(request.imei);
        equipo.setColor(request.color);
        equipo.setObservaciones(request.observaciones);

        equipoRepository.persist(equipo);

        return toResponse(equipo);
    }

    private EquipoResponse toResponse(Equipo equipo) {
        EquipoResponse response = new EquipoResponse();

        response.id = equipo.getId();
        response.clienteId = equipo.getCliente().getId();
        response.clienteNombre = equipo.getCliente().getNombre();
        response.marca = equipo.getMarca();
        response.modelo = equipo.getModelo();
        response.imei = equipo.getImei();
        response.color = equipo.getColor();
        response.observaciones = equipo.getObservaciones();

        return response;
    }
}