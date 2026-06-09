package com.examen.api.backend.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginRequest {
    
    @NotBlank(message = "El campo usuario es obligatorio")
    private String usuario;

    @NotBlank(message = "El campo password es obligatorio")
    private String password;

}
