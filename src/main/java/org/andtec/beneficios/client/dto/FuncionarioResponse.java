package org.andtec.beneficios.client.dto;



import java.time.LocalDate;


public record FuncionarioResponse (
    Long id,
    String nome,
    String cpf,
    String cargo,
    Double salario,
    LocalDate dataDeAdmissao,
    LocalDate dataDeDemissao,
    FuncionarioStatusEnum status

) {}