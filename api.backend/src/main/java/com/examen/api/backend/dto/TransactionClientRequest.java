package com.examen.api.backend.dto;

import lombok.Data;

@Data
public class TransactionClientRequest {
    
    private String operacion;
    private String importe;
    private String cliente;
    private String secreto;

}
