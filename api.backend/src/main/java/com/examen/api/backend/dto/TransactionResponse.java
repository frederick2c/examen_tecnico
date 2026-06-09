package com.examen.api.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransactionResponse {
    
    private String id;
    private String estatus;
    private String referencia;
    private String operacion;

}
