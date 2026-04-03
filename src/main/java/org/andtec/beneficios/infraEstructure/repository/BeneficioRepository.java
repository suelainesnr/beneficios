package org.andtec.beneficios.infraEstructure.repository;

import org.andtec.beneficios.infraEstructure.entity.Beneficio;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BeneficioRepository extends JpaRepository<Beneficio, Long> {

    List<Beneficio> findByFuncionarioIdAndAtivo(Long funcionarioId, Boolean ativo);
}
