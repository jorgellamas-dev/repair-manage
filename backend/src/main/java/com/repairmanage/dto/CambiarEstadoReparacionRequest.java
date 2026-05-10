package com.repairmanage.dto;

import com.repairmanage.domain.enums.EstadoReparacion;
import jakarta.validation.constraints.NotNull;

public class CambiarEstadoReparacionRequest {

    @NotNull
    public EstadoReparacion estado;

    public String observacion;
}