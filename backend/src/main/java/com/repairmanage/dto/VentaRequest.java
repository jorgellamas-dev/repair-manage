package com.repairmanage.dto;

import jakarta.validation.Valid;

import java.util.List;

public class VentaRequest {

    public Long clienteId;

    @Valid
    public List<VentaItemRequest> items;
}