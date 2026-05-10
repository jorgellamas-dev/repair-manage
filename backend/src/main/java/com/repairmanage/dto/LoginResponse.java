package com.repairmanage.dto;

public class LoginResponse {

    public String token;
    public String tokenType = "Bearer";
    public Long usuarioId;
    public String nombre;
    public String email;
    public String rol;
}