package org.andtec.beneficios.client;

import org.andtec.beneficios.client.dto.FuncionarioResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "cadastro-funcionario", url = "http://localhost:8082/api/v1/funcionarios")
public interface FuncionarioClient {

    @GetMapping("/{id}")
    ResponseEntity<FuncionarioResponse> buscarFuncionarioPorId(@PathVariable("id") Long id);

}
