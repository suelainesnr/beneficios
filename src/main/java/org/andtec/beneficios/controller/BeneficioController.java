package org.andtec.beneficios.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.andtec.beneficios.business.BeneficioService;
import org.andtec.beneficios.dtos.AtualizarBeneficioRequest;
import org.andtec.beneficios.dtos.BeneficioRequest;
import org.andtec.beneficios.dtos.BeneficioResponse;
import org.andtec.beneficios.infraEstructure.entity.Beneficio;
import org.andtec.beneficios.mapper.BeneficioMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;



    @RestController
    @RequestMapping("/api/v1/beneficios")
    @RequiredArgsConstructor
    @Tag(name = "Benefícios", description = "Endpoints para gerenciamento de benefícios dos funcionários")
    public class BeneficioController {

        private final BeneficioService beneficioService;
        private final BeneficioMapper beneficioMapper;

        @PostMapping
        @ResponseStatus(HttpStatus.CREATED)
        @Operation(
                summary = "Cadastrar benefício",
                description = "Cria um novo benefício para um funcionário"
        )
        @ApiResponses(value = {
                @ApiResponse(responseCode = "201", description = "Benefício criado com sucesso",
                        content = @Content(mediaType = "application/json",
                                schema = @Schema(implementation = BeneficioResponse.class))),
                @ApiResponse(responseCode = "400", description = "Dados inválidos")
        })
        public ResponseEntity<BeneficioResponse> salvarBeneficio(
                @RequestBody
                @Valid
                @io.swagger.v3.oas.annotations.parameters.RequestBody(
                        description = "Dados para criação do benefício",
                        required = true,
                        content = @Content(schema = @Schema(implementation = BeneficioRequest.class))
                )
                BeneficioRequest beneficioRequest) {

            Beneficio beneficioEntity = beneficioMapper.toEntity(beneficioRequest);
            Beneficio beneficioSalvo = beneficioService.salvarBeneficio(beneficioRequest);
            BeneficioResponse beneficioResponse = beneficioMapper.toDto(beneficioSalvo);

            return ResponseEntity.status(HttpStatus.CREATED).body(beneficioResponse);
        }

        @PutMapping("/{id}")
        @Operation(
                summary = "Atualizar benefício",
                description = "Atualiza os dados de um benefício existente pelo ID"
        )
        @ApiResponses(value = {
                @ApiResponse(responseCode = "200", description = "Benefício atualizado com sucesso",
                        content = @Content(schema = @Schema(implementation = BeneficioResponse.class))),
                @ApiResponse(responseCode = "400", description = "Requisição inválida"),
                @ApiResponse(responseCode = "404", description = "Benefício não encontrado")
        })
        public ResponseEntity<BeneficioResponse> atualizarBeneficioPorId(
                @Parameter(description = "ID do benefício", example = "1")
                @PathVariable Long id,

                @RequestBody
                @Valid
                @io.swagger.v3.oas.annotations.parameters.RequestBody(
                        description = "Dados para atualização do benefício",
                        required = true,
                        content = @Content(schema = @Schema(implementation = AtualizarBeneficioRequest.class))
                )
                AtualizarBeneficioRequest atualizarBeneficioRequest) {

            Beneficio beneficioAtualizado = beneficioService.atualizarBeneficio(id, atualizarBeneficioRequest);
            return ResponseEntity.ok(beneficioMapper.toDto(beneficioAtualizado));
        }

        @GetMapping("/{id}")
        @Operation(
                summary = "Buscar benefício por ID",
                description = "Retorna um benefício específico pelo seu ID"
        )
        @ApiResponses(value = {
                @ApiResponse(responseCode = "200", description = "Benefício encontrado",
                        content = @Content(schema = @Schema(implementation = BeneficioResponse.class))),
                @ApiResponse(responseCode = "404", description = "Benefício não encontrado")
        })
        public ResponseEntity<BeneficioResponse> buscarBeneficioPorId(
                @Parameter(description = "ID do benefício", example = "1")
                @PathVariable Long id) {

            Beneficio beneficio = beneficioService.buscarBeneficioPorId(id);
            return ResponseEntity.ok(beneficioMapper.toDto(beneficio));
        }

        @GetMapping("/funcionario/{funcionarioId}")
        @Operation(
                summary = "Listar benefícios por funcionário",
                description = "Retorna uma lista de benefícios de um funcionário, podendo filtrar por status ativo"
        )
        @ApiResponses(value = {
                @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso",
                        content = @Content(array = @ArraySchema(schema = @Schema(implementation = BeneficioResponse.class))))
        })
        public ResponseEntity<List<BeneficioResponse>> buscarBeneficiosPorFuncionarioId(
                @Parameter(description = "ID do funcionário", example = "10")
                @PathVariable Long funcionarioId,

                @Parameter(description = "Filtrar benefícios ativos (true) ou inativos (false)", example = "true")
                @RequestParam Boolean ativo) {

            return ResponseEntity.ok(
                    beneficioService.listarBeneficiosPorFuncionarioId(funcionarioId, ativo)
            );
        }

        @PutMapping("/{id}/desativar")
        @Operation(
                summary = "Desativar benefício",
                description = "Desativa um benefício pelo ID"
        )
        @ApiResponses(value = {
                @ApiResponse(responseCode = "200", description = "Benefício desativado com sucesso",
                        content = @Content(schema = @Schema(implementation = BeneficioResponse.class))),
                @ApiResponse(responseCode = "404", description = "Benefício não encontrado")
        })
        public ResponseEntity<BeneficioResponse> desativarBeneficioPorId(
                @Parameter(description = "ID do benefício", example = "1")
                @PathVariable Long id) {

            Beneficio beneficioDesativado = beneficioService.desativarBeneficio(id);
            return ResponseEntity.ok(beneficioMapper.toDto(beneficioDesativado));
        }

        @PutMapping("/{id}/ativar")
        @Operation(
                summary = "Ativar benefício",
                description = "Ativa um benefício pelo ID"
        )
        @ApiResponses(value = {
                @ApiResponse(responseCode = "200", description = "Benefício ativado com sucesso",
                        content = @Content(schema = @Schema(implementation = BeneficioResponse.class))),
                @ApiResponse(responseCode = "404", description = "Benefício não encontrado")
        })
        public ResponseEntity<BeneficioResponse> ativarBeneficioPorId(
                @Parameter(description = "ID do benefício", example = "1")
                @PathVariable Long id) {

            Beneficio beneficioAtivado = beneficioService.ativarBeneficio(id);
            return ResponseEntity.ok(beneficioMapper.toDto(beneficioAtivado));
        }
    }

