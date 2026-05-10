package com.repairmanage.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;

public class CajaResumenResponse {

    public LocalDate fecha;
    public BigDecimal totalGeneral;
    public Map<String, BigDecimal> totalPorMetodo;
}