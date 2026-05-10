package com.repairmanage.api;

import com.repairmanage.domain.entity.Pago;
import com.repairmanage.domain.entity.Reparacion;
import com.repairmanage.domain.entity.Venta;
import com.repairmanage.dto.PagoRequest;
import com.repairmanage.dto.PagoResponse;
import com.repairmanage.repository.PagoRepository;
import com.repairmanage.repository.ReparacionRepository;
import com.repairmanage.repository.VentaRepository;

import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import com.repairmanage.dto.CajaResumenResponse;
import java.math.BigDecimal;
import java.util.Map;
import java.util.stream.Collectors;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Path("/pagos")
@RolesAllowed({"ADMIN", "CAJA"})
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PagoResource {

    @Inject
    PagoRepository pagoRepository;

    @Inject
    VentaRepository ventaRepository;

    @Inject
    ReparacionRepository reparacionRepository;

    @POST
    @Transactional
    public PagoResponse crear(@Valid PagoRequest request) {

        if ((request.ventaId == null && request.reparacionId == null)
                || (request.ventaId != null && request.reparacionId != null)) {
            throw new BadRequestException("Debe informar ventaId o reparacionId, pero no ambos");
        }

        Pago pago = new Pago();

        if (request.ventaId != null) {
            Venta venta = ventaRepository.findById(request.ventaId);

            if (venta == null) {
                throw new NotFoundException("Venta no encontrada");
            }

            pago.setVenta(venta);
        }

        if (request.reparacionId != null) {
            Reparacion reparacion = reparacionRepository.findById(request.reparacionId);

            if (reparacion == null) {
                throw new NotFoundException("Reparación no encontrada");
            }

            pago.setReparacion(reparacion);
        }

        pago.setMetodo(request.metodo);
        pago.setMonto(request.monto);
        pago.setObservacion(request.observacion);

        pagoRepository.persist(pago);

        return toResponse(pago);
    }

    @GET
    public List<PagoResponse> listar() {
        return pagoRepository.listAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @GET
    @Path("/hoy")
    public List<PagoResponse> listarHoy() {
        LocalDate hoy = LocalDate.now();

        return pagoRepository.list(
                "fecha between ?1 and ?2",
                hoy.atStartOfDay(),
                hoy.atTime(LocalTime.MAX))
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private PagoResponse toResponse(Pago pago) {
        PagoResponse response = new PagoResponse();

        response.id = pago.getId();
        response.metodo = pago.getMetodo().name();
        response.monto = pago.getMonto();
        response.observacion = pago.getObservacion();
        response.fecha = pago.getFecha();

        if (pago.getVenta() != null) {
            response.ventaId = pago.getVenta().getId();
        }

        if (pago.getReparacion() != null) {
            response.reparacionId = pago.getReparacion().getId();
        }

        return response;
    }

    @GET
    @Path("/hoy/resumen")
    public CajaResumenResponse resumenHoy() {
        LocalDate hoy = LocalDate.now();

        List<Pago> pagos = pagoRepository.list(
                "fecha between ?1 and ?2",
                hoy.atStartOfDay(),
                hoy.atTime(LocalTime.MAX));

        BigDecimal totalGeneral = pagos.stream()
                .map(Pago::getMonto)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Map<String, BigDecimal> totalPorMetodo = pagos.stream()
                .collect(Collectors.groupingBy(
                        p -> p.getMetodo().name(),
                        Collectors.reducing(
                                BigDecimal.ZERO,
                                Pago::getMonto,
                                BigDecimal::add)));

        CajaResumenResponse response = new CajaResumenResponse();
        response.fecha = hoy;
        response.totalGeneral = totalGeneral;
        response.totalPorMetodo = totalPorMetodo;

        return response;
    }
}