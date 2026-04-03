package org.andtec.beneficios.business;

import feign.FeignException;
import lombok.RequiredArgsConstructor;
import org.andtec.beneficios.client.dto.FuncionarioResponse;
import org.andtec.beneficios.dtos.AtualizarBeneficioRequest;
import org.andtec.beneficios.dtos.BeneficioRequest;
import org.andtec.beneficios.dtos.BeneficioResponse;
import org.andtec.beneficios.exceptions.BeneficioNotFoundException;
import org.andtec.beneficios.exceptions.FuncionarioServiceException;
import org.andtec.beneficios.infraEstructure.entity.Beneficio;
import org.andtec.beneficios.infraEstructure.repository.BeneficioRepository;
import org.andtec.beneficios.mapper.BeneficioMapper;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BeneficioService {

    private final BeneficioRepository beneficioRepository;
    private final BeneficioMapper beneficioMapper;
    private final FuncionarioClientService funcionarioClientService;

    public Beneficio salvarBeneficio(BeneficioRequest beneficioRequest) {

        FuncionarioResponse funcionarioResponse= null;


        try {
            funcionarioResponse = funcionarioClientService
                    .buscarFuncionarioPorId(beneficioRequest.funcionarioId());

        } catch (FeignException.NotFound e) {
            throw new IllegalArgumentException(
                    "Funcionário não encontrado para o ID: " + beneficioRequest.funcionarioId()
            );

        } catch (FeignException e) {
            throw new FuncionarioServiceException(
                    "Erro ao comunicar com o serviço de funcionário"
            );
        }
                funcionarioClientService.buscarFuncionarioPorId(beneficioRequest.funcionarioId());
        BigDecimal total = beneficioRequest.porcentagemEmpresa()
                .add(beneficioRequest.porcentagemFuncionario());

        validarPorcentagens(total);

        Beneficio beneficio = beneficioMapper.toEntity(beneficioRequest);
        beneficio.setAtivo(true);

        return beneficioRepository.save(beneficio);


    }

    private static void validarPorcentagens(BigDecimal total) {
        if(total.compareTo(BigDecimal.valueOf(100)) != 0){
            throw new IllegalArgumentException("A soma das porcentagens deve ser igual a 100%");
        }
    }

    public Beneficio atualizarBeneficio(Long id, AtualizarBeneficioRequest atualizarBeneficioRequest) {

        Beneficio beneficio = beneficioRepository.findById(id)
                .orElseThrow(() -> new BeneficioNotFoundException("Benefício não encontrado"));

        BigDecimal empresa = atualizarBeneficioRequest.porcentagemEmpresa() != null
                ? atualizarBeneficioRequest.porcentagemEmpresa()
                : beneficio.getPorcentagemEmpresa();

        BigDecimal funcionario = atualizarBeneficioRequest.porcentagemFuncionario() != null
                ? atualizarBeneficioRequest.porcentagemFuncionario()
                : beneficio.getPorcentagemFuncionario();

        validarPorcentagens(empresa.add(funcionario));

        if (atualizarBeneficioRequest.porcentagemEmpresa() != null)
            beneficio.setPorcentagemEmpresa(atualizarBeneficioRequest.porcentagemEmpresa());

        if (atualizarBeneficioRequest.porcentagemFuncionario() != null)
            beneficio.setPorcentagemFuncionario(atualizarBeneficioRequest.porcentagemFuncionario());

        return beneficioRepository.save(beneficio);
    }

    public Beneficio ativarBeneficio(Long id) {
        Beneficio beneficio = beneficioRepository.findById(id)
                .orElseThrow(() -> new BeneficioNotFoundException("Benefício não encontrado"));

        if (beneficio.getAtivo()) {
            throw new IllegalStateException("Benefício já está ativo");
        }

        beneficio.setAtivo(true);
        return beneficioRepository.save(beneficio);
    }
    public Beneficio desativarBeneficio(Long id) {
        Beneficio beneficio = beneficioRepository.findById(id)
                .orElseThrow(() -> new BeneficioNotFoundException("Benefício não encontrado"));

        if (!beneficio.getAtivo()) {
            throw new IllegalStateException("Benefício já está inativo");
        }

        beneficio.setAtivo(false);
        return beneficioRepository.save(beneficio);
    }

    public Beneficio buscarBeneficioPorId(Long id) {
        return beneficioRepository.findById(id)
                .orElseThrow(() -> new BeneficioNotFoundException("Benefício não encontrado"));
    }


   public List<BeneficioResponse> listarBeneficiosPorFuncionarioId(Long funcionarioId, Boolean ativo) {
        List<Beneficio> beneficios = beneficioRepository.findByFuncionarioIdAndAtivo(funcionarioId, ativo);
        return beneficioMapper.toDtoList(beneficios);
    }






}
