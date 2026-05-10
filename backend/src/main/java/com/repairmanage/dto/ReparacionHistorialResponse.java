package com.repairmanage.dto;

import java.time.LocalDateTime;

public class ReparacionHistorialResponse {

    public Long id;
    public Long reparacionId;
    public String estadoAnterior;
    public String estadoNuevo;
    public String observacion;
    public LocalDateTime fecha;
}