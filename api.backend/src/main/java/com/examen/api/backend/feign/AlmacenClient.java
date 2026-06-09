package com.examen.api.backend.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.examen.api.backend.dto.TransactionRequest;
import com.examen.api.backend.dto.TransactionResponse;

@FeignClient(
    name = "api-backend",
    url = "${almacen.api.url}"
)
public interface AlmacenClient {
    
    @PostMapping("/api/transacciones")
    TransactionResponse  guardar(@RequestBody TransactionRequest request);

}
