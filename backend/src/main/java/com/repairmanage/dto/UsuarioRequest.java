package com.repairmanage.dto;

import com.repairmanage.domain.enums.RolUsuario;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class UsuarioRequest {

    @NotBlank
    public String nombre;

    @Email
    @NotBlank
    public String email;

    @NotBlank
    public String password;

    @NotNull
    public RolUsuario rol;
}