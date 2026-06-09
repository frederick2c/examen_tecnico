package com.examen.api.backend.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.examen.api.backend.model.Transaction;

public interface TransactionClientRepository extends JpaRepository<Transaction, Long> {

    @Modifying
    @Transactional
    @Query("UPDATE Transaction t SET t.estatus = 'Cancelada' WHERE t.id = :id AND t.referencia = :referencia")
    int cancelar(@Param("id") Long id, @Param("referencia") String referencia);
    
    Page<Transaction> findAll(Pageable pageable);

}
