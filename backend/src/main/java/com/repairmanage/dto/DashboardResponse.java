package com.repairmanage.dto;

import java.math.BigDecimal;
import java.util.Map;

public class DashboardResponse {

    public long reparacionesAbiertas;
    public long reparacionesListas;
    public long reparacionesEntregadas;
    public long ventasHoy;
    public BigDecimal cajaHoy;
    public Map<String, Long> reparacionesPorEstado;
}