package com.repairmanage.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public class ReparacionRequest {

    @NotNull
    public Long clienteId;

    @NotNull
    public Long equipoId;

    @NotBlank
    public String problemaDeclarado;

    public String diagnostico;

    public String observacionesInternas;

    public BigDecimal presupuesto;

    public BigDecimal senia;
}