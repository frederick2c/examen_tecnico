package com.examen.api.backend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "transacciones")
public class Transaction {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String operacion;

    @Column(nullable = false, length = 20)
    private String importe;

    @Column(nullable = false, length = 100)
    private String cliente;

    @Column(length = 6)
    private String referencia;

    @Column(nullable = false, length = 20)
    private String estatus;

    @Column(length = 255)
    private String secreto;

}
