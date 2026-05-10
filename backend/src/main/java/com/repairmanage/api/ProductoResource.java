package com.repairmanage.api;

import com.repairmanage.domain.entity.Producto;
import com.repairmanage.dto.ProductoRequest;
import com.repairmanage.dto.ProductoResponse;
import com.repairmanage.repository.ProductoRepository;

import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/productos")
@RolesAllowed({"ADMIN", "VENDEDOR"})
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProductoResource {

    @Inject
    ProductoRepository productoRepository;

    @GET
    public List<ProductoResponse> listar() {
        return productoRepository.list("activo", true)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @POST
    @Transactional
    public ProductoResponse crear(@Valid ProductoRequest request) {
        Producto producto = new Producto();

        producto.setNombre(request.nombre);
        producto.setCategoria(request.categoria);
        producto.setMarca(request.marca);
        producto.setModeloCompatible(request.modeloCompatible);
        producto.setStock(request.stock);
        producto.setPrecioCosto(request.precioCosto);
        producto.setPrecioVenta(request.precioVenta);
        producto.setModelo(request.modelo);
        producto.setColor(request.color);
        producto.setGb(request.gb);
        producto.setCondicionBateria(request.condicionBateria);
        producto.setImei(request.imei);
        producto.setManejaStock(request.manejaStock != null ? request.manejaStock : false);
        productoRepository.persist(producto);

        return toResponse(producto);
    }

    private ProductoResponse toResponse(Producto producto) {
        ProductoResponse response = new ProductoResponse();

        response.id = producto.getId();
        response.nombre = producto.getNombre();
        response.categoria = producto.getCategoria();
        response.marca = producto.getMarca();
        response.modeloCompatible = producto.getModeloCompatible();
        response.stock = producto.getStock();
        response.precioCosto = producto.getPrecioCosto();
        response.precioVenta = producto.getPrecioVenta();
        response.modelo = producto.getModelo();
        response.color = producto.getColor();
        response.gb = producto.getGb();
        response.condicionBateria = producto.getCondicionBateria();
        response.imei = producto.getImei();
        response.manejaStock = producto.getManejaStock();
        return response;
    }
}