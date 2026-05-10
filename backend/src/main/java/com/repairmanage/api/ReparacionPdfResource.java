package com.repairmanage.api;

import com.repairmanage.domain.entity.Reparacion;
import com.repairmanage.repository.ReparacionRepository;
import com.repairmanage.service.PdfService;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.time.format.DateTimeFormatter;

@Path("/reparaciones/{id}/pdf")
public class ReparacionPdfResource {

    @Inject
    ReparacionRepository reparacionRepository;

    @Inject
    PdfService pdfService;

    @GET
    @Path("/orden")
    @Produces("application/pdf")
    public Response generarOrden(@PathParam("id") Long id) {

        Reparacion reparacion = reparacionRepository.findById(id);

        if (reparacion == null) {
            throw new NotFoundException("Reparación no encontrada");
        }

        String html = generarHtmlOrden(reparacion);

        byte[] pdf = pdfService.generarPdfDesdeHtml(html);

        return Response.ok(pdf, "application/pdf")
                .header("Content-Disposition", "inline; filename=\"orden-reparacion-" + id + ".pdf\"")
                .build();
    }

    private String generarHtmlOrden(Reparacion r) {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        String fechaIngreso = r.getFechaIngreso() != null
                ? r.getFechaIngreso().format(formatter)
                : "-";

        return """
                <html>
                <head>
                    <style>
                        body {
                            font-family: Arial, sans-serif;
                            font-size: 13px;
                            color: #222;
                        }
                        h1 {
                            text-align: center;
                            font-size: 22px;
                            margin-bottom: 20px;
                        }
                        .box {
                            border: 1px solid #ccc;
                            padding: 12px;
                            margin-bottom: 12px;
                            border-radius: 6px;
                        }
                        .title {
                            font-weight: bold;
                            font-size: 15px;
                            margin-bottom: 8px;
                        }
                        .row {
                            margin-bottom: 5px;
                        }
                        .label {
                            font-weight: bold;
                        }
                        .firma {
                            margin-top: 60px;
                            display: flex;
                            justify-content: space-between;
                        }
                        .firma div {
                            width: 45%%;
                            text-align: center;
                            border-top: 1px solid #000;
                            padding-top: 6px;
                        }
                    </style>
                </head>
                <body>
                    <h1>Orden de Reparación</h1>

                    <div class="box">
                        <div class="title">Datos de la reparación</div>
                        <div class="row"><span class="label">Orden:</span> #%s</div>
                        <div class="row"><span class="label">Fecha ingreso:</span> %s</div>
                        <div class="row"><span class="label">Estado:</span> %s</div>
                    </div>

                    <div class="box">
                        <div class="title">Cliente</div>
                        <div class="row"><span class="label">Nombre:</span> %s</div>
                        <div class="row"><span class="label">Teléfono:</span> %s</div>
                        <div class="row"><span class="label">Email:</span> %s</div>
                    </div>

                    <div class="box">
                        <div class="title">Equipo</div>
                        <div class="row"><span class="label">Marca:</span> %s</div>
                        <div class="row"><span class="label">Modelo:</span> %s</div>
                        <div class="row"><span class="label">IMEI:</span> %s</div>
                        <div class="row"><span class="label">Color:</span> %s</div>
                    </div>

                    <div class="box">
                        <div class="title">Problema declarado</div>
                        <div>%s</div>
                    </div>

                    <div class="box">
                        <div class="title">Diagnóstico / Presupuesto</div>
                        <div class="row"><span class="label">Diagnóstico:</span> %s</div>
                        <div class="row"><span class="label">Presupuesto:</span> $%s</div>
                        <div class="row"><span class="label">Seña:</span> $%s</div>
                    </div>

                    <div class="box">
                        <div class="title">Condiciones</div>
                        <div>
                            El cliente declara entregar el equipo en el estado indicado.
                            La reparación queda sujeta a diagnóstico técnico.
                            Los presupuestos pueden variar si se detectan fallas adicionales.
                        </div>
                    </div>

                    <div class="firma">
                        <div>Firma cliente</div>
                        <div>Firma técnico</div>
                    </div>
                </body>
                </html>
                """.formatted(
                r.getId(),
                fechaIngreso,
                r.getEstado().name(),
                r.getCliente().getNombre(),
                r.getCliente().getTelefono(),
                r.getCliente().getEmail() != null ? r.getCliente().getEmail() : "-",
                r.getEquipo().getMarca(),
                r.getEquipo().getModelo(),
                r.getEquipo().getImei() != null ? r.getEquipo().getImei() : "-",
                r.getEquipo().getColor() != null ? r.getEquipo().getColor() : "-",
                r.getProblemaDeclarado(),
                r.getDiagnostico() != null ? r.getDiagnostico() : "-",
                r.getPresupuesto() != null ? r.getPresupuesto() : "0.00",
                r.getSenia() != null ? r.getSenia() : "0.00");
    }
}