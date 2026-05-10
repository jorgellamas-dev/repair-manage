package com.repairmanage.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ClienteRequest {

    @NotBlank
    @Size(max = 150)
    public String nombre;

    @NotBlank
    @Size(max = 50)
    public String telefono;

    @Size(max = 150)
    public String email;

    @Size(max = 50)
    public String documento;

}