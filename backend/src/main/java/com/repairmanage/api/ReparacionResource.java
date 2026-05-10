package com.repairmanage.api;

import com.repairmanage.domain.entity.Cliente;
import com.repairmanage.domain.entity.Equipo;
import com.repairmanage.domain.entity.Reparacion;
import com.repairmanage.dto.ReparacionRequest;
import com.repairmanage.dto.ReparacionResponse;
import com.repairmanage.repository.ClienteRepository;
import com.repairmanage.repository.EquipoRepository;
import com.repairmanage.repository.ReparacionRepository;

import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import com.repairmanage.domain.entity.ReparacionHistorial;
import com.repairmanage.dto.CambiarEstadoReparacionRequest;
import com.repairmanage.dto.ReparacionHistorialResponse;
import com.repairmanage.repository.ReparacionHistorialRepository;
import com.repairmanage.domain.enums.EstadoReparacion;
import java.util.List;

@Path("/reparaciones")
@RolesAllowed({"ADMIN", "TECNICO"})
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ReparacionResource {

    @Inject
    ReparacionRepository reparacionRepository;

    @Inject
    ClienteRepository clienteRepository;

    @Inject
    EquipoRepository equipoRepository;

    @Inject
    ReparacionHistorialRepository historialRepository;

    @GET
    public List<ReparacionResponse> listar(
            @QueryParam("estado") EstadoReparacion estado,
            @QueryParam("clienteId") Long clienteId) {

        return reparacionRepository.buscar(estado, clienteId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @POST
    @Transactional
    public ReparacionResponse crear(@Valid ReparacionRequest request) {

        Cliente cliente = clienteRepository.findById(request.clienteId);

        if (cliente == null) {
            throw new NotFoundException("Cliente no encontrado");
        }

        Equipo equipo = equipoRepository.findById(request.equipoId);

        if (equipo == null) {
            throw new NotFoundException("Equipo no encontrado");
        }

        Reparacion reparacion = new Reparacion();

        reparacion.setCliente(cliente);
        reparacion.setEquipo(equipo);
        reparacion.setProblemaDeclarado(request.problemaDeclarado);
        reparacion.setDiagnostico(request.diagnostico);
        reparacion.setObservacionesInternas(request.observacionesInternas);
        reparacion.setPresupuesto(request.presupuesto);
        reparacion.setSenia(request.senia);

        reparacionRepository.persist(reparacion);

        return toResponse(reparacion);
    }

    private ReparacionResponse toResponse(Reparacion reparacion) {

        ReparacionResponse response = new ReparacionResponse();

        response.id = reparacion.getId();

        response.clienteId = reparacion.getCliente().getId();
        response.clienteNombre = reparacion.getCliente().getNombre();

        response.equipoId = reparacion.getEquipo().getId();
        response.equipoDescripcion = reparacion.getEquipo().getMarca() + " " +
                reparacion.getEquipo().getModelo();

        response.problemaDeclarado = reparacion.getProblemaDeclarado();
        response.diagnostico = reparacion.getDiagnostico();
        response.presupuesto = reparacion.getPresupuesto();
        response.senia = reparacion.getSenia();
        response.estado = reparacion.getEstado().name();
        response.facturada = reparacion.getFacturada();

        return response;
    }

    @PUT
    @Path("/{id}/estado")
    @Transactional
    public ReparacionResponse cambiarEstado(
            @PathParam("id") Long id,
            @Valid CambiarEstadoReparacionRequest request) {
        Reparacion reparacion = reparacionRepository.findById(id);

        if (reparacion == null) {
            throw new NotFoundException("Reparación no encontrada");
        }

        ReparacionHistorial historial = new ReparacionHistorial();
        historial.setReparacion(reparacion);
        historial.setEstadoAnterior(reparacion.getEstado());
        historial.setEstadoNuevo(request.estado);
        historial.setObservacion(request.observacion);

        reparacion.setEstado(request.estado);

        historialRepository.persist(historial);

        return toResponse(reparacion);
    }

    @GET
    @Path("/{id}/historial")
    public List<ReparacionHistorialResponse> historial(@PathParam("id") Long id) {

        Reparacion reparacion = reparacionRepository.findById(id);

        if (reparacion == null) {
            throw new NotFoundException("Reparación no encontrada");
        }

        return historialRepository.list("reparacion.id", id)
                .stream()
                .map(this::toHistorialResponse)
                .toList();
    }

    private ReparacionHistorialResponse toHistorialResponse(ReparacionHistorial historial) {

        ReparacionHistorialResponse response = new ReparacionHistorialResponse();

        response.id = historial.getId();
        response.reparacionId = historial.getReparacion().getId();

        response.estadoAnterior = historial.getEstadoAnterior() != null
                ? historial.getEstadoAnterior().name()
                : null;

        response.estadoNuevo = historial.getEstadoNuevo().name();
        response.observacion = historial.getObservacion();
        response.fecha = historial.getFecha();

        return response;
    }
}