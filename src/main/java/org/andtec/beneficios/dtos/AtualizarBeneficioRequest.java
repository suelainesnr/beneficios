package org.andtec.beneficios.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

@Schema(description = "DTO de requisição para atualização de benefício")
public record AtualizarBeneficioRequest(
        @DecimalMin(value = "0.00", message = "A porcentagem da empresa deve ser no mínimo 0%")
        @DecimalMax(value = "100.00", message = "A porcentagem da empresa deve ser no máximo 100%")
        @NotNull
        @Schema(description = "Porcentagem do benefício custeada pela empresa, deve ser um valor entre 0% e 100%")
        BigDecimal porcentagemEmpresa,
        @DecimalMin(value = "0.00", message = "A porcentagem do funcionário deve ser no mínimo 0%")
        @DecimalMax(value = "100.00", message = "A porcentagem do funcionário deve ser no máximo 100%")
        @NotNull
        @Schema(description = "Porcentagem do benefício custeada pelo funcionário, deve ser um valor entre 0% e 100%")
        BigDecimal porcentagemFuncionario
) {
}
