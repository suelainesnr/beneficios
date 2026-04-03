package org.andtec.beneficios.business;

import lombok.RequiredArgsConstructor;
import org.andtec.beneficios.client.FuncionarioClient;
import org.andtec.beneficios.client.dto.FuncionarioResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FuncionarioClientService {
    private final FuncionarioClient funcionarioClient;

    public FuncionarioResponse buscarFuncionarioPorId(Long id) {
        return funcionarioClient.buscarFuncionarioPorId(id).getBody();
    }


}
