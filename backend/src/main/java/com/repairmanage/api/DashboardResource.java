package com.repairmanage.api;

import com.repairmanage.domain.entity.Pago;
import com.repairmanage.domain.entity.Reparacion;
import com.repairmanage.domain.enums.EstadoReparacion;
import com.repairmanage.dto.DashboardResponse;
import com.repairmanage.repository.PagoRepository;
import com.repairmanage.repository.ReparacionRepository;
import com.repairmanage.repository.VentaRepository;

import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

@Path("/dashboard")
@RolesAllowed({"ADMIN", "CAJA", "TECNICO"})
@Produces(MediaType.APPLICATION_JSON)
public class DashboardResource {

    @Inject
    ReparacionRepository reparacionRepository;

    @Inject
    VentaRepository ventaRepository;

    @Inject
    PagoRepository pagoRepository;

    @GET
    public DashboardResponse obtener() {
        LocalDate hoy = LocalDate.now();

        long reparacionesAbiertas = reparacionRepository.count(
                "estado not in ?1",
                Arrays.asList(
                        EstadoReparacion.ENTREGADO,
                        EstadoReparacion.CANCELADO
                )
        );

        long reparacionesListas = reparacionRepository.count(
                "estado",
                EstadoReparacion.LISTO_PARA_RETIRAR
        );

        long reparacionesEntregadas = reparacionRepository.count(
                "estado",
                EstadoReparacion.ENTREGADO
        );

        long ventasHoy = ventaRepository.count(
                "fecha between ?1 and ?2",
                hoy.atStartOfDay(),
                hoy.atTime(LocalTime.MAX)
        );

        BigDecimal cajaHoy = pagoRepository.list(
                        "fecha between ?1 and ?2",
                        hoy.atStartOfDay(),
                        hoy.atTime(LocalTime.MAX)
                )
                .stream()
                .map(Pago::getMonto)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Map<String, Long> reparacionesPorEstado =
                reparacionRepository.listAll()
                        .stream()
                        .collect(Collectors.groupingBy(
                                r -> r.getEstado().name(),
                                Collectors.counting()
                        ));

        DashboardResponse response = new DashboardResponse();

        response.reparacionesAbiertas = reparacionesAbiertas;
        response.reparacionesListas = reparacionesListas;
        response.reparacionesEntregadas = reparacionesEntregadas;
        response.ventasHoy = ventasHoy;
        response.cajaHoy = cajaHoy;
        response.reparacionesPorEstado = reparacionesPorEstado;

        return response;
    }
}