package com.examen.api.backend.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examen.api.backend.dto.TransactionRequest;
import com.examen.api.backend.dto.TransactionResponse;
import com.examen.api.backend.service.TransactionService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/transacciones")
@RequiredArgsConstructor
public class TransactionController {
    
    private final TransactionService transaccionService;

    @PostMapping
    public ResponseEntity<TransactionResponse> registrar(@Valid @RequestBody TransactionRequest request) {
        return ResponseEntity.ok(transaccionService.procesar(request));
    }
    

}
