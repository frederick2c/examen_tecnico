package com.examen.api.backend.service;

import java.util.Random;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.examen.api.backend.dto.TransactionClientCancel;
import com.examen.api.backend.dto.TransactionClientRequest;
import com.examen.api.backend.dto.TransactionClientResponse;
import com.examen.api.backend.model.Transaction;
import com.examen.api.backend.repository.TransactionClientRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TransactionClientService {
    
    private final TransactionClientRepository transactionClientRepository;

    @Transactional
    public TransactionClientResponse guardar(TransactionClientRequest request) {
        String referencia = String.valueOf(100000 + new Random().nextInt(900000));
        Transaction transaccion = new Transaction(
            null, 
            request.getOperacion(),
            request.getImporte(),
            request.getCliente(),
            referencia,
            "Aprobada",
            request.getSecreto()
        );
        Transaction guardada = transactionClientRepository.save(transaccion);
        return new TransactionClientResponse(
            String.valueOf(guardada.getId()),
            guardada.getEstatus(),
            guardada.getReferencia(),
            guardada.getOperacion()
        );
    }

    @Transactional
    public boolean cancelar(TransactionClientCancel request) {
        return transactionClientRepository.cancelar(request.getId(), request.getReferencia()) > 0;
    }

    public Page<Transaction> listar(int page, int size, String sortBy, String direction) {
        Sort sort = direction.equalsIgnoreCase("desc")
            ? Sort.by(sortBy).descending()
            : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        return transactionClientRepository.findAll(pageable);
    }

}
