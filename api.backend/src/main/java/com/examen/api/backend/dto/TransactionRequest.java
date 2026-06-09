package com.examen.api.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class TransactionRequest {
    
    private final String PATRON_ALFABETICO = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\\\\\\\s]+$";
    private final int MINIMO = 2;
    private final int MAXIMO = 50;

    @NotBlank(message = "El campo operaci\u00F3n es obligatorio")
    @Pattern(
        regexp = PATRON_ALFABETICO,
        message = "El campo operaci\u00F3n solo puede contener caracteres alfab\u00E9ticos"
    )
    @Size(
        min = MINIMO,
        max = MAXIMO,
        message = "El campo operaci\u00F3n debe tener entre 2 y 50 caracteres"
    )
    private String operacion;

    @NotBlank(message = "El campo importe no puede estar vac\u00EDo")
    @Pattern(
        regexp = "^\\d{1,10}\\.\\d{2}$",
        message = "El campo importe debe tener formato de moneda, (Ej: 100.00)"
    )
    private String importe;

    @NotBlank(message = "El campo cliente no puede estar vac\u00EDo")
    @Pattern(
        regexp = PATRON_ALFABETICO,
        message = "El campo cliente solo acepta caracteres alfabéticos"
    )
    @Size(
        min = MINIMO,
        max = (MAXIMO * 2),
        message = "El campo cliente debe tener entre 2 y 100 caracteres"
    )
    private String cliente;

     @NotBlank(message = "El campo secreto no puede estar vac\u00EDo")
    private String secreto;

}
