package com.repairmanage.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class VentaItemRequest {

    @NotNull
    public Long productoId;

    @NotNull
    @Positive
    public Integer cantidad;
}