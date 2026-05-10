package com.repairmanage.api;

import com.repairmanage.domain.entity.*;
import com.repairmanage.dto.*;
import com.repairmanage.repository.*;

import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import java.math.BigDecimal;
import java.util.List;

@Path("/ventas")
@RolesAllowed({"ADMIN", "VENDEDOR", "CAJA"})
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class VentaResource {

    @Inject
    VentaRepository ventaRepository;

    @Inject
    ProductoRepository productoRepository;

    @Inject
    ClienteRepository clienteRepository;

    @POST
    @Transactional
    public VentaResponse crear(@Valid VentaRequest request) {

        Venta venta = new Venta();

        if (request.clienteId != null) {

            Cliente cliente = clienteRepository.findById(request.clienteId);

            if (cliente == null) {
                throw new NotFoundException("Cliente no encontrado");
            }

            venta.setCliente(cliente);
        }

        BigDecimal total = BigDecimal.ZERO;

        for (VentaItemRequest itemRequest : request.items) {

            Producto producto = productoRepository.findById(itemRequest.productoId);

            if (producto == null) {
                throw new NotFoundException("Producto no encontrado");
            }

            if (Boolean.TRUE.equals(producto.getManejaStock())
                    && producto.getStock() < itemRequest.cantidad) {
                throw new BadRequestException(
                        "Stock insuficiente para " + producto.getNombre());
            }

            VentaItem item = new VentaItem();

            item.setVenta(venta);
            item.setProducto(producto);
            item.setCantidad(itemRequest.cantidad);
            item.setPrecioUnitario(producto.getPrecioVenta());

            BigDecimal subtotal = producto.getPrecioVenta()
                    .multiply(BigDecimal.valueOf(itemRequest.cantidad));

            item.setSubtotal(subtotal);

            venta.getItems().add(item);

            total = total.add(subtotal);

            if (Boolean.TRUE.equals(producto.getManejaStock())) {
                producto.setStock(producto.getStock() - itemRequest.cantidad);
            }
        }

        venta.setTotal(total);

        ventaRepository.persist(venta);

        VentaResponse response = new VentaResponse();

        response.id = venta.getId();
        response.total = venta.getTotal();

        if (venta.getCliente() != null) {
            response.clienteNombre = venta.getCliente().getNombre();
        }

        return response;
    }

    @GET
    public List<VentaResponse> listar() {

        return ventaRepository.listAll()
                .stream()
                .map(v -> {
                    VentaResponse r = new VentaResponse();

                    r.id = v.getId();
                    r.total = v.getTotal();

                    if (v.getCliente() != null) {
                        r.clienteNombre = v.getCliente().getNombre();
                    }

                    return r;
                })
                .toList();
    }
}