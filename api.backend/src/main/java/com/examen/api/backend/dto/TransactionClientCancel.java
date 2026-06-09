package com.examen.api.backend.dto;

import lombok.Data;

@Data
public class TransactionClientCancel {

    private Long id;
    private String referencia;
    private String estatus;

}
