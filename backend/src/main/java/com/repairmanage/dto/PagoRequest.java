package com.repairmanage.dto;

import com.repairmanage.domain.enums.MetodoPago;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public class PagoRequest {

    public Long ventaId;

    public Long reparacionId;

    @NotNull
    public MetodoPago metodo;

    @NotNull
    @Positive
    public BigDecimal monto;

    public String observacion;
}