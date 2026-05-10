package com.repairmanage.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

public class ProductoRequest {

    @NotBlank
    @Size(max = 150)
    public String nombre;

    @NotBlank
    @Size(max = 100)
    public String categoria;

    @Size(max = 100)
    public String marca;

    @Size(max = 150)
    public String modeloCompatible;

    @NotNull
    @PositiveOrZero
    public Integer stock;

    @PositiveOrZero
    public BigDecimal precioCosto;

    @NotNull
    @PositiveOrZero
    public BigDecimal precioVenta;

    public String modelo;
    public String color;
    public Integer gb;
    public Integer condicionBateria;
    public String imei;
    public Boolean manejaStock;
}