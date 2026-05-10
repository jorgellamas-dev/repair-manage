package com.repairmanage.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class PagoResponse {

    public Long id;
    public Long ventaId;
    public Long reparacionId;
    public String metodo;
    public BigDecimal monto;
    public String observacion;
    public LocalDateTime fecha;
}