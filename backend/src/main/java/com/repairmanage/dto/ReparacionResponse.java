package com.repairmanage.dto;

import java.math.BigDecimal;

public class ReparacionResponse {

    public Long id;

    public Long clienteId;
    public String clienteNombre;

    public Long equipoId;
    public String equipoDescripcion;

    public String problemaDeclarado;

    public String diagnostico;

    public BigDecimal presupuesto;

    public BigDecimal senia;

    public String estado;

    public Boolean facturada;
}