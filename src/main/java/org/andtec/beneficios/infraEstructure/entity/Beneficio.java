package org.andtec.beneficios.infraEstructure.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name="tb_beneficios")
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Beneficio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DescricaoBeneficioEnum descricao;

    @Column(nullable = false)
    private Long funcionarioId;

    @Column(nullable = false)
    private BigDecimal porcentagemEmpresa;

    @Column(nullable = false)
    private BigDecimal porcentagemFuncionario;

    @Column(nullable = false)
    private Boolean ativo;
}
