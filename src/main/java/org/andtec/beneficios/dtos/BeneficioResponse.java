package org.andtec.beneficios.dtos;


import org.andtec.beneficios.infraEstructure.entity.DescricaoBeneficioEnum;

import java.math.BigDecimal;

public record BeneficioResponse(
        Long id,
        DescricaoBeneficioEnum descricao,
        Boolean ativo,
        Long funcionarioId,
        BigDecimal porcentagemEmpresa,
        BigDecimal porcentagemFuncionario

) {
}
