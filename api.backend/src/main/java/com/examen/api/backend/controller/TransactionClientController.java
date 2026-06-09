package com.examen.api.backend.controller;

import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examen.api.backend.dto.TransactionClientCancel;
import com.examen.api.backend.dto.TransactionClientRequest;
import com.examen.api.backend.dto.TransactionClientResponse;
import com.examen.api.backend.model.Transaction;
import com.examen.api.backend.service.TransactionClientService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/cliente/transacciones")
@RequiredArgsConstructor
public class TransactionClientController {
    
    private final TransactionClientService transactionClientService;

    @PostMapping
    public ResponseEntity<TransactionClientResponse> guardar(@RequestBody TransactionClientRequest request) {
        return ResponseEntity.ok(transactionClientService.guardar(request));
    }

    @PatchMapping
    public ResponseEntity<Map<String, String>> cancelar(@RequestBody  TransactionClientCancel request) {
        boolean actualizado = transactionClientService.cancelar(request);
        if (actualizado) {
            return ResponseEntity.ok(Map.of("mensaje", "Transacci\u00F3n cancelada"));
        }
        return ResponseEntity
            .status(HttpStatus.NOT_FOUND)
            .body(Map.of("error", "No se encontr\u00F3n la transacci\u00F3n con los datos actuales"));
    }

    @GetMapping
    public ResponseEntity<Page<Transaction>> listar(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size,
        @RequestParam(defaultValue = "id") String sortBy,
        @RequestParam(defaultValue = "asc") String direction) {
        return ResponseEntity.ok(transactionClientService.listar(page, size, sortBy, direction));
    }
    

}
