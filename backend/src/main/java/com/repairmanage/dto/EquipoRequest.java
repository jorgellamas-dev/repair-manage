package com.repairmanage.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class EquipoRequest {

    @NotNull
    public Long clienteId;

    @NotBlank
    @Size(max = 100)
    public String marca;

    @NotBlank
    @Size(max = 100)
    public String modelo;

    @Size(max = 50)
    public String imei;

    @Size(max = 50)
    public String color;

    @Size(max = 1000)
    public String observaciones;
}