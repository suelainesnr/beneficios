# Especificação da API REST - Cadastro de Benefícios de Funcionários

## 1. Visão Geral

Esta API fornece endpoints para gerenciar benefícios de funcionários. O serviço de funcionários é desacoplado desta aplicação, portanto, apenas o `funcionarioId` é armazenado para referência.

## 2. Modelo de Dados

### Benefício
```
{
  id: Long (gerado automaticamente),
  funcionarioId: Long (obrigatório, referência ao serviço de funcionários),
  descricaoDoBeneficio: Enum (obrigatório, valores pré-definidos),
  porcentagemEmpresa: BigDecimal (obrigatório, range 0-100),
  porcentagemFuncionario: BigDecimal (obrigatório, range 0-100),
  ativo: Boolean (obrigatório, padrão: true)
}
```

### Enum - DescricaoDoBeneficio
```
- VALE_REFEICAO
- VALE_TRANSPORTE
- SEGURO_SAUDE
- AUXILIO_EDUCACAO
- AUXILIO_CRECHE
- VALE_COMBUSTIVEL
- AUXILIO_MORADIA
- PLANO_ODONTOLOGICO
```

## 3. Regras de Negócio

### RN-01: Campos Obrigatórios na Criação
- Todos os campos devem ser fornecidos para criar um benefício
- O campo `ativo` será definido como `true` por padrão se não fornecido

### RN-02: Campos Editáveis
- Apenas `porcentagemEmpresa` e `porcentagemFuncionario` podem ser alterados
- Demais campos são imutáveis após criação

### RN-03: Validações
- `porcentagemEmpresa` deve estar entre 0 e 100 (inclusive)
- `porcentagemFuncionario` deve estar entre 0 e 100 (inclusive)
- `funcionarioId` deve ser um número positivo
- Não pode haver dois benefícios com o mesmo `funcionarioId` e `descricaoDoBeneficio`

### RN-04: Exclusão Lógica
- Benefícios não devem ser deletados (DELETE HTTP)
- Apenas desativados alterando o campo `ativo` para `false`

## 4. Endpoints

### 4.1 Criar Benefício
**POST** `/api/v1/beneficios`

**Request Body:**
```json
{
  "funcionarioId": 1,
  "descricaoDoBeneficio": "VALE_REFEICAO",
  "porcentagemEmpresa": 80,
  "porcentagemFuncionario": 20,
  "ativo": true
}
```

**Response (201 Created):**
```json
{
  "id": 1,
  "funcionarioId": 1,
  "descricaoDoBeneficio": "VALE_REFEICAO",
  "porcentagemEmpresa": 80,
  "porcentagemFuncionario": 20,
  "ativo": true
}
```

**Possíveis Erros:**
- `400 Bad Request`: Campos obrigatórios faltando ou valores inválidos
- `409 Conflict`: Benefício duplicado para o mesmo funcionário

---

### 4.2 Atualizar Benefício (Apenas Porcentagens)
**PUT** `/api/v1/beneficios/{id}`

**Request Body:**
```json
{
  "porcentagemEmpresa": 75,
  "porcentagemFuncionario": 25
}
```

**Response (200 OK):**
```json
{
  "id": 1,
  "funcionarioId": 1,
  "descricaoDoBeneficio": "VALE_REFEICAO",
  "porcentagemEmpresa": 75,
  "porcentagemFuncionario": 25,
  "ativo": true
}
```

**Possíveis Erros:**
- `400 Bad Request`: Valores de porcentagem inválidos
- `404 Not Found`: Benefício não encontrado
- `422 Unprocessable Entity`: Tentativa de alterar campos não editáveis

---

### 4.3 Ativar Benefício
**PATCH** `/api/v1/beneficios/{id}/ativar`

**Request Body:** (vazio)

**Response (200 OK):**
```json
{
  "id": 1,
  "funcionarioId": 1,
  "descricaoDoBeneficio": "VALE_REFEICAO",
  "porcentagemEmpresa": 75,
  "porcentagemFuncionario": 25,
  "ativo": true
}
```

**Possíveis Erros:**
- `404 Not Found`: Benefício não encontrado
- `400 Bad Request`: Benefício já está ativo

---

### 4.4 Desativar Benefício
**PATCH** `/api/v1/beneficios/{id}/desativar`

**Request Body:** (vazio)

**Response (200 OK):**
```json
{
  "id": 1,
  "funcionarioId": 1,
  "descricaoDoBeneficio": "VALE_REFEICAO",
  "porcentagemEmpresa": 75,
  "porcentagemFuncionario": 25,
  "ativo": false
}
```

**Possíveis Erros:**
- `404 Not Found`: Benefício não encontrado
- `400 Bad Request`: Benefício já está inativo

---

### 4.5 Listar Benefícios do Funcionário
**GET** `/api/v1/beneficios/funcionario/{funcionarioId}`

**Query Parameters (opcionais):**
- `ativo` (boolean): Filtrar apenas benefícios ativos ou inativos

**Response (200 OK):**
```json
[
  {
    "id": 1,
    "funcionarioId": 1,
    "descricaoDoBeneficio": "VALE_REFEICAO",
    "porcentagemEmpresa": 75,
    "porcentagemFuncionario": 25,
    "ativo": true
  },
  {
    "id": 2,
    "funcionarioId": 1,
    "descricaoDoBeneficio": "VALE_TRANSPORTE",
    "porcentagemEmpresa": 100,
    "porcentagemFuncionario": 0,
    "ativo": true
  }
]
```

**Possíveis Erros:**
- `400 Bad Request`: ID de funcionário inválido

---

### 4.6 Obter Benefício por ID
**GET** `/api/v1/beneficios/{id}`

**Response (200 OK):**
```json
{
  "id": 1,
  "funcionarioId": 1,
  "descricaoDoBeneficio": "VALE_REFEICAO",
  "porcentagemEmpresa": 75,
  "porcentagemFuncionario": 25,
  "ativo": true
}
```

**Possíveis Erros:**
- `404 Not Found`: Benefício não encontrado

---

## 5. Guia de Implementação

### 5.1 Estrutura de Pastas Recomendada
```
src/main/java/org/andtec/beneficios/
├── BeneficiosApplication.java
├── config/
│   └── ApplicationConfig.java
├── controller/
│   └── BeneficioController.java
├── service/
│   ├── BeneficioService.java
│   └── BeneficioValidator.java
├── repository/
│   └── BeneficioRepository.java
├── entity/
│   ├── Beneficio.java
│   └── DescricaoDoBeneficio.java (enum)
├── dto/
│   ├── BeneficioRequest.java
│   ├── BeneficioResponse.java
│   └── AtualizarBeneficioRequest.java
├── exception/
│   ├── BeneficioNotFoundException.java
│   ├── BeneficioDuplicadoException.java
│   └── GlobalExceptionHandler.java
└── mapper/
    └── BeneficioMapper.java
```

### 5.2 Passos de Implementação

#### Passo 1: Criar o Enum DescricaoDoBeneficio
- Localização: `entity/DescricaoDoBeneficio.java`
- Incluir todos os valores listados na seção 2
- Adicionar validações se necessário

#### Passo 2: Criar a Entidade Beneficio
- Localização: `entity/Beneficio.java`
- Anotações JPA: `@Entity`, `@Table`
- Campos com validações de constraint:
  - `@NotNull` para campos obrigatórios
  - `@DecimalMin` e `@DecimalMax` para porcentagens
  - `@Unique` para combinação funcionarioId + descricaoDoBeneficio
- Adicionar auditoria (createdAt, updatedAt) se desejado

#### Passo 3: Criar o Repository
- Localização: `repository/BeneficioRepository.java`
- Estender `JpaRepository<Beneficio, Long>`
- Métodos customizados:
  - `List<Beneficio> findByFuncionarioId(Long funcionarioId)`
  - `List<Beneficio> findByFuncionarioIdAndAtivo(Long funcionarioId, Boolean ativo)`
  - `Optional<Beneficio> findByFuncionarioIdAndDescricaoDoBeneficio(...)`

#### Passo 4: Criar DTOs
- `BeneficioRequest.java`: Para criação (com validações)
- `AtualizarBeneficioRequest.java`: Para atualização (apenas porcentagens)
- `BeneficioResponse.java`: Para resposta da API
- Usar `@Valid` e anotações de validação (`@NotNull`, `@Min`, `@Max`, etc.)

#### Passo 5: Criar Exceções Customizadas
- `BeneficioNotFoundException.java`
- `BeneficioDuplicadoException.java`
- Classe `GlobalExceptionHandler.java` com `@ControllerAdvice` para tratar exceções

#### Passo 6: Criar o Service
- Localização: `service/BeneficioService.java`
- Implementar métodos:
  - `criar(BeneficioRequest)`
  - `atualizar(Long id, AtualizarBeneficioRequest)`
  - `ativar(Long id)`
  - `desativar(Long id)`
  - `obterPorId(Long id)`
  - `listarPorFuncionarioId(Long funcionarioId, Boolean ativo)`
- Validações de negócio:
  - Verificar duplicatas
  - Validar porcentagens
  - Validar campos imutáveis

#### Passo 7: Criar o Controller
- Localização: `controller/BeneficioController.java`
- Anotação de base: `@RestController` com `@RequestMapping("/api/v1/beneficios")`
- Implementar endpoints conforme seção 4
- Usar `@Valid` e `@Validated` para validação automática
- Retornar `ResponseEntity` com status HTTP apropriados

#### Passo 8: Configurar Application Properties
- Arquivo: `src/main/resources/application.properties`
- Configurações recomendadas:
  ```properties
  # JPA/Hibernate
  spring.jpa.hibernate.ddl-auto=update
  spring.jpa.show-sql=false
  spring.jpa.properties.hibernate.format_sql=true
  
  # H2 (se usar para desenvolvimento)
  spring.h2.console.enabled=true
  spring.datasource.url=jdbc:h2:mem:testdb
  
  # API Documentation (Swagger/SpringDoc - opcional)
  springdoc.api-docs.path=/v3/api-docs
  springdoc.swagger-ui.path=/swagger-ui.html
  ```

### 5.3 Dependências Necessárias (já presentes no pom.xml)
- Spring Boot Starter Web
- Spring Boot Starter Data JPA
- Spring Boot Starter Validation
- H2 Database Console

### 5.4 Dependências Opcionais Recomendadas
- **Lombok**: Para reduzir boilerplate
  ```xml
  <dependency>
    <groupId>org.projectlombok</groupId>
    <artifactId>lombok</artifactId>
    <optional>true</optional>
  </dependency>
  ```

- **SpringDoc OpenAPI** (Swagger): Para documentação automática
  ```xml
  <dependency>
    <groupId>org.springdoc</groupId>
    <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
    <version>2.0.2</version>
  </dependency>
  ```

- **MapStruct**: Para mapeamento entre entidades e DTOs
  ```xml
  <dependency>
    <groupId>org.mapstruct</groupId>
    <artifactId>mapstruct</artifactId>
    <version>1.5.5.Final</version>
  </dependency>
  ```

## 6. Testes Recomendados

### 6.1 Testes Unitários (Service)
- Testar criação com dados válidos
- Testar criação com dados inválidos
- Testar atualização de porcentagens
- Testar tentativa de atualizar campos imutáveis
- Testar ativação/desativação
- Testar listagem por funcionário

### 6.2 Testes de Integração (Controller)
- Testar todos os endpoints com dados válidos
- Testar tratamento de exceções
- Testar validações de entrada
- Testar status HTTP esperados

### 6.3 Tecnologias
- JUnit 5 (já incluído no Spring Boot)
- Mockito (para mocks)
- Spring Boot Test
- AssertJ (para assertions fluentes)

## 7. Considerações de Segurança

- Validar `funcionarioId` antes de processar (mesmo que o serviço esteja desacoplado)
- Usar HTTPS em produção
- Implementar autenticação/autorização (OAuth2, JWT) se necessário
- Implementar rate limiting nos endpoints
- Adicionar logs de auditoria para alterações
- Validar valores de porcentagem para evitar valores negativos ou superiores a 100

## 8. Exemplo de Fluxo Completo

1. **Criar benefício**
   ```
   POST /api/v1/beneficios
   {
     "funcionarioId": 1,
     "descricaoDoBeneficio": "VALE_REFEICAO",
     "porcentagemEmpresa": 80,
     "porcentagemFuncionario": 20
   }
   → 201 Created
   ```

2. **Listar benefícios do funcionário**
   ```
   GET /api/v1/beneficios/funcionario/1
   → 200 OK com lista de benefícios
   ```

3. **Atualizar porcentagens**
   ```
   PUT /api/v1/beneficios/1
   {
     "porcentagemEmpresa": 90,
     "porcentagemFuncionario": 10
   }
   → 200 OK
   ```

4. **Desativar benefício**
   ```
   PATCH /api/v1/beneficios/1/desativar
   → 200 OK
   ```

5. **Ativar benefício**
   ```
   PATCH /api/v1/beneficios/1/ativar
   → 200 OK
   ```

## 9. Versionamento de API

- Versão atual: **v1**
- Localizado em: `/api/v1/beneficios`
- Se futuras alterações forem necessárias, usar `/api/v2/...` mantendo compatibilidade com v1

---

**Última Atualização**: 2026-03-05
**Autor**: Especificação Técnica
**Status**: Pronto para Implementação

