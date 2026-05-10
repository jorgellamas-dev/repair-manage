package com.repairmanage.api;

import com.repairmanage.domain.entity.Reparacion;
import com.repairmanage.domain.entity.ReparacionFoto;
import com.repairmanage.dto.ReparacionFotoResponse;
import com.repairmanage.repository.ReparacionFotoRepository;
import com.repairmanage.repository.ReparacionRepository;

import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import org.jboss.resteasy.reactive.RestForm;
import org.jboss.resteasy.reactive.multipart.FileUpload;

import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

@Path("/reparaciones/{reparacionId}/fotos")
public class ReparacionFotoResource {

    @Inject
    ReparacionRepository reparacionRepository;

    @Inject
    ReparacionFotoRepository fotoRepository;

    @POST
    @Consumes(MediaType.MULTIPART_FORM_DATA)
    @Produces(MediaType.APPLICATION_JSON)
    @Transactional
    public ReparacionFotoResponse subir(
            @PathParam("reparacionId") Long reparacionId,
            @RestForm("file") FileUpload file
    ) throws IOException {

        Reparacion reparacion = reparacionRepository.findById(reparacionId);

        if (reparacion == null) {
            throw new NotFoundException("Reparación no encontrada");
        }

        ReparacionFoto foto = new ReparacionFoto();
        foto.setReparacion(reparacion);
        foto.setNombreArchivo(file.fileName());
        foto.setContentType(file.contentType());
        foto.setData(Files.readAllBytes(file.uploadedFile()));

        fotoRepository.persist(foto);

        return toResponse(foto);
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<ReparacionFotoResponse> listar(@PathParam("reparacionId") Long reparacionId) {
        return fotoRepository.list("reparacion.id", reparacionId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @GET
    @Path("/{fotoId}/archivo")
    public Response verArchivo(
            @PathParam("reparacionId") Long reparacionId,
            @PathParam("fotoId") Long fotoId
    ) {
        ReparacionFoto foto = fotoRepository.findById(fotoId);

        if (foto == null || !foto.getReparacion().getId().equals(reparacionId)) {
            throw new NotFoundException("Foto no encontrada");
        }

        return Response.ok(foto.getData(), foto.getContentType())
                .header("Content-Disposition", "inline; filename=\"" + foto.getNombreArchivo() + "\"")
                .build();
    }

    private ReparacionFotoResponse toResponse(ReparacionFoto foto) {
        ReparacionFotoResponse response = new ReparacionFotoResponse();

        response.id = foto.getId();
        response.reparacionId = foto.getReparacion().getId();
        response.nombreArchivo = foto.getNombreArchivo();
        response.contentType = foto.getContentType();
        response.fecha = foto.getFecha();

        return response;
    }
}