package com.examen.api.backend.service;

import org.springframework.stereotype.Service;

import com.examen.api.backend.dto.TransactionRequest;
import com.examen.api.backend.dto.TransactionResponse;
import com.examen.api.backend.feign.AlmacenClient;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TransactionService {
    
    private final AESService aesService;
    private final AlmacenClient almacenClient;

    public TransactionResponse procesar(TransactionRequest request) {
        String secretoDescifrado = aesService.descifrar(request.getSecreto());
        request.setSecreto(secretoDescifrado);
        return almacenClient.guardar(request);
    }

}
