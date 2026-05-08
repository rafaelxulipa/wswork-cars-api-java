# 🚗 WS Work Cars API — Java

API REST desenvolvida em **Java 21 + Spring Boot 3.2** como resposta ao teste técnico da **WS Work**.  
Implementa um sistema de gerenciamento de veículos com CRUD completo de Carros, Marcas e Modelos, expondo um endpoint compatível com o frontend React.

---

## 📋 Requisitos do teste — todos atendidos

| # | Requisito | Status | Detalhes |
|---|-----------|--------|----------|
| 1 | Spring Boot + Spring Data JPA + PostgreSQL | ✅ | Spring Boot 3.2, JPA/Hibernate, Flyway para migrations |
| 2 | Endpoint `/api/cars` no formato de `cars.json` | ✅ | Retorna `{ "cars": [...] }` idêntico ao JSON do teste |
| 3 | Configuração de CORS | ✅ | `CorsFilter` global — suporta qualquer origem (configurável) |
| 4 | CRUD de Carros, Marcas e Modelos | ✅ | 15 endpoints REST com validação e tratamento de erros |
| 5 | Explicação do código e decisões | ✅ | Seções abaixo + documentação Word |

---

## 🛠️ Tecnologias

| Tecnologia | Versão | Justificativa |
|---|---|---|
| Java | 21 (LTS) | Versão LTS mais recente; Records nativos eliminam Lombok nos DTOs |
| Spring Boot | 3.2.5 | Framework principal; versão estável com suporte a Java 21 |
| Spring Data JPA | 3.2.5 | Abstração sobre Hibernate; repositórios com zero boilerplate |
| PostgreSQL | 16 | Banco relacional robusto, amplamente usado em produção |
| Flyway | 10 | Versionamento e execução automática de migrações SQL |
| Lombok | 1.18 | Reduz boilerplate em entidades (getters/setters/builder) |
| Bean Validation | 3.0 | Validação declarativa nos DTOs com anotações padrão Jakarta |
| H2 | 2.x | Banco em memória usado exclusivamente nos testes |
| JUnit 5 + Mockito | padrão SB | Testes unitários e de integração |

---

## 🗄️ Modelo de dados (ER)

```
┌─────────────┐        ┌────────────────────────┐        ┌──────────────────────────────┐
│   Marca     │        │        Modelo          │        │           Carro              │
├─────────────┤  1─N   ├────────────────────────┤  1─N   ├──────────────────────────────┤
│ id          │◄───────│ id                     │◄───────│ id                           │
│ nome_marca  │        │ marca_id               │        │ timestamp_cadastro           │
└─────────────┘        │ nome                   │        │ modelo_id                    │
                       │ valor_fipe             │        │ ano                          │
                       └────────────────────────┘        │ combustivel                  │
                                                         │ num_portas                   │
                                                         │ cor                          │
                                                         └──────────────────────────────┘
```

---

## 🚀 Como rodar

### Pré-requisitos

- **Java 21+** — [Instalar via SDKMAN](https://sdkman.io): `sdk install java 21-tem`
- **Maven 3.9+** — `sdk install maven`
- **Docker + Docker Compose** — [Docker Desktop](https://www.docker.com/products/docker-desktop/)

### 1. Clonar o repositório

```bash
git clone <url-do-repositorio>
cd wswork-cars-api-java
```

### 2. Subir o PostgreSQL com Docker

```bash
docker-compose up -d
```

Isso sobe um PostgreSQL 16 na porta **5432** com:
- Banco: `wswork_cars`
- Usuário: `wswork`
- Senha: `wswork123`

Aguarde o health check passar:

```bash
docker-compose ps   # Status deve ser "healthy"
```

### 3. Rodar a aplicação

```bash
./mvnw spring-boot:run
```

A API estará disponível em `http://localhost:8080`.

O **Flyway** executa automaticamente ao iniciar:
- `V1__create_tables.sql` — cria as tabelas `marca`, `modelo` e `carro`
- `V2__seed_data.sql` — insere dados iniciais (5 marcas, 9 modelos, 5 carros)

### 4. Verificar que está funcionando

```bash
curl http://localhost:8080/api/cars
```

Resposta esperada:
```json
{
  "cars": [
    {
      "id": 1,
      "timestampCadastro": 1696549488,
      "modeloId": 1,
      "ano": 2014,
      "combustivel": "FLEX",
      "numPortas": 4,
      "cor": "BRANCA",
      "nomeModelo": "Corolla",
      "valor": 120000.00,
      "brand": 1
    }
  ]
}
```

---

## 🧪 Testes

Os testes usam **H2 em memória** — não precisam do Docker rodando.

```bash
./mvnw test
```

### Suíte de testes

| Classe | Tipo | O que testa |
|---|---|---|
| `MarcaServiceTest` | Unitário (Mockito) | listar, buscar por ID, criar (duplicada e nova), lançamento de exceções |
| `CarroControllerIntegrationTest` | Integração (MockMvc + H2) | GET `/api/cars`, POST com dados válidos/inválidos, DELETE, 404 |

---

## 📡 Referência completa dos endpoints

### Item 2 — Endpoint para o frontend

```
GET /api/cars
```

Retorna a listagem no formato exato de `https://wswork.com.br/cars.json`, pronto para ser consumido pelo frontend React.

**Resposta:**
```json
{
  "cars": [
    {
      "id": 1,
      "timestampCadastro": 1696549488,
      "modeloId": 1,
      "ano": 2014,
      "combustivel": "FLEX",
      "numPortas": 4,
      "cor": "BRANCA",
      "nomeModelo": "Corolla",
      "valor": 120000.00,
      "brand": 1
    }
  ]
}
```

---

### Marcas — `/api/marcas`

#### `GET /api/marcas` — Listar todas
```bash
curl http://localhost:8080/api/marcas
```
```json
[
  { "id": 1, "nomeMarca": "Toyota" },
  { "id": 2, "nomeMarca": "Volkswagen" }
]
```

#### `GET /api/marcas/{id}` — Buscar por ID
```bash
curl http://localhost:8080/api/marcas/1
```
```json
{ "id": 1, "nomeMarca": "Toyota" }
```

#### `POST /api/marcas` — Criar
```bash
curl -X POST http://localhost:8080/api/marcas \
  -H "Content-Type: application/json" \
  -d '{ "nomeMarca": "Honda" }'
```
**Retorna 201 Created:**
```json
{ "id": 6, "nomeMarca": "Honda" }
```

#### `PUT /api/marcas/{id}` — Atualizar
```bash
curl -X PUT http://localhost:8080/api/marcas/6 \
  -H "Content-Type: application/json" \
  -d '{ "nomeMarca": "Honda Motors" }'
```

#### `DELETE /api/marcas/{id}` — Remover
```bash
curl -X DELETE http://localhost:8080/api/marcas/6
# Retorna 204 No Content
```

---

### Modelos — `/api/modelos`

#### `GET /api/modelos` — Listar todos
```bash
curl http://localhost:8080/api/modelos
```
```json
[
  {
    "id": 1,
    "marcaId": 1,
    "nomeMarca": "Toyota",
    "nome": "Corolla",
    "valorFipe": 120000.00
  }
]
```

#### `POST /api/modelos` — Criar
```bash
curl -X POST http://localhost:8080/api/modelos \
  -H "Content-Type: application/json" \
  -d '{
    "marcaId": 1,
    "nome": "Camry",
    "valorFipe": 185000.00
  }'
```

#### `PUT /api/modelos/{id}` — Atualizar
```bash
curl -X PUT http://localhost:8080/api/modelos/1 \
  -H "Content-Type: application/json" \
  -d '{
    "marcaId": 1,
    "nome": "Corolla Cross",
    "valorFipe": 145000.00
  }'
```

#### `DELETE /api/modelos/{id}` — Remover
```bash
curl -X DELETE http://localhost:8080/api/modelos/10
# Retorna 204 No Content
```

---

### Carros — `/api/carros`

#### `GET /api/carros` — Listar todos
```bash
curl http://localhost:8080/api/carros
```
```json
[
  {
    "id": 1,
    "timestampCadastro": 1696549488,
    "modeloId": 1,
    "nomeModelo": "Corolla",
    "marcaId": 1,
    "nomeMarca": "Toyota",
    "ano": 2014,
    "combustivel": "FLEX",
    "numPortas": 4,
    "cor": "BRANCA"
  }
]
```

#### `POST /api/carros` — Criar novo carro
```bash
curl -X POST http://localhost:8080/api/carros \
  -H "Content-Type: application/json" \
  -d '{
    "modeloId": 1,
    "ano": 2024,
    "combustivel": "flex",
    "numPortas": 4,
    "cor": "azul"
  }'
```
> Combustível e cor são normalizados para MAIÚSCULAS automaticamente.  
> O `timestamp_cadastro` é gerado automaticamente pelo servidor.

**Retorna 201 Created:**
```json
{
  "id": 6,
  "timestampCadastro": 1715123456,
  "modeloId": 1,
  "nomeModelo": "Corolla",
  "marcaId": 1,
  "nomeMarca": "Toyota",
  "ano": 2024,
  "combustivel": "FLEX",
  "numPortas": 4,
  "cor": "AZUL"
}
```

#### `PUT /api/carros/{id}` — Atualizar
```bash
curl -X PUT http://localhost:8080/api/carros/1 \
  -H "Content-Type: application/json" \
  -d '{
    "modeloId": 2,
    "ano": 2023,
    "combustivel": "GASOLINA",
    "numPortas": 4,
    "cor": "PRATA"
  }'
```

#### `DELETE /api/carros/{id}` — Remover
```bash
curl -X DELETE http://localhost:8080/api/carros/1
# Retorna 204 No Content
```

---

## ❌ Tratamento de erros

Todos os erros seguem o formato **ProblemDetail (RFC 9457)** nativo do Spring Boot 3.

### 404 Not Found
```json
{
  "type": "about:blank",
  "title": "Not Found",
  "status": 404,
  "detail": "Carro não encontrado(a) com id: 999"
}
```

### 422 Unprocessable Entity — validação
```json
{
  "type": "about:blank",
  "title": "Unprocessable Entity",
  "status": 422,
  "detail": "Dados inválidos",
  "errors": {
    "modeloId": "ID do modelo é obrigatório",
    "cor": "Cor é obrigatória"
  }
}
```

### 409 Conflict — duplicidade
```json
{
  "type": "about:blank",
  "title": "Conflict",
  "status": 409,
  "detail": "Já existe uma marca com o nome: Toyota"
}
```

---

## 🔒 CORS

Configurado via `CorsConfig.java` (implementação como `CorsFilter` — aplica-se inclusive a preflight OPTIONS):

```java
config.setAllowedOriginPatterns(List.of("*"));       // qualquer origem
config.setAllowedMethods(List.of("GET","POST","PUT","DELETE","OPTIONS"));
config.setAllowedHeaders(List.of("*"));
```

> **Produção:** substitua `"*"` pelo domínio real do frontend, ex: `"https://wswork-cars.vercel.app"`.

---

## 🏗️ Arquitetura e estrutura do código

```
src/main/java/br/com/wswork/cars/
├── CarsApplication.java        # Entry point Spring Boot
├── config/
│   └── CorsConfig.java         # Configuração global de CORS
├── model/
│   ├── Marca.java              # Entidade JPA — tabela marca
│   ├── Modelo.java             # Entidade JPA — tabela modelo
│   └── Carro.java              # Entidade JPA — tabela carro
├── dto/
│   ├── MarcaRequest.java       # Payload de entrada (Record)
│   ├── MarcaResponse.java      # Payload de saída (Record)
│   ├── ModeloRequest.java
│   ├── ModeloResponse.java
│   ├── CarroRequest.java
│   ├── CarroResponse.java
│   └── CarroListagemResponse.java  # Formato específico do item 2
├── repository/
│   ├── MarcaRepository.java    # JpaRepository + queries customizadas
│   ├── ModeloRepository.java
│   └── CarroRepository.java
├── service/
│   ├── MarcaService.java       # Regras de negócio + transações
│   ├── ModeloService.java
│   └── CarroService.java
├── controller/
│   ├── MarcaController.java    # Endpoints REST
│   ├── ModeloController.java
│   └── CarroController.java
└── exception/
    ├── ResourceNotFoundException.java
    └── GlobalExceptionHandler.java
```

### Fluxo de uma requisição

```
HTTP Request
    │
    ▼
Controller        ← valida @Valid, mapeia rota, retorna status HTTP
    │
    ▼
Service           ← lógica de negócio, @Transactional, lança exceções
    │
    ▼
Repository        ← Spring Data JPA, queries JPQL com JOIN FETCH
    │
    ▼
PostgreSQL        ← banco de dados
```

---

## 🔑 Decisões técnicas

### Records para DTOs
Java 21 permite Records nativos — imutáveis, sem boilerplate e com `equals/hashCode` automático. Mais expressivos que classes com Lombok para objetos de transferência.

### Separação Request/Response
DTOs de entrada (Request) e saída (Response) separados evitam expor campos internos da entidade e permitem evoluir o contrato da API sem alterar o modelo de dados.

### Flyway para migrações
Scripts SQL versionados em `db/migration/`. Garante que o schema seja reproduzível em qualquer ambiente — desenvolvimento, CI e produção. O seed de dados (`V2`) usa os mesmos registros do `cars.json` do teste.

### JOIN FETCH para evitar N+1
Carros têm modelo, que tem marca. Sem `JOIN FETCH`, buscar 10 carros geraria 21 queries. As queries JPQL customizadas nos repositórios carregam tudo em uma única consulta.

### `@Transactional` nos serviços
Garante rollback automático em caso de qualquer erro durante operações de escrita. Mantém consistência mesmo em operações compostas (buscar entidade + salvar).

### ProblemDetail (RFC 9457)
Formato padronizado de erro suportado nativamente pelo Spring Boot 3. Clientes da API recebem respostas de erro estruturadas e previsíveis.

### CorsFilter vs @CrossOrigin
`@CrossOrigin` por anotação não intercepta requisições OPTIONS (preflight) em todos os cenários. O `CorsFilter` registrado como bean aplica-se a toda a cadeia de filtros, garantindo suporte completo ao protocolo CORS.

### H2 nos testes
Isola completamente os testes de qualquer infraestrutura externa. `MODE=PostgreSQL` minimiza divergências de dialeto. O Flyway é desabilitado nos testes — o `ddl-auto: create-drop` recria o schema a cada execução.

---

## 🐳 Docker Compose

```yaml
# docker-compose.yml
services:
  postgres:
    image: postgres:16-alpine
    ports:
      - "5432:5432"
    environment:
      POSTGRES_DB: wswork_cars
      POSTGRES_USER: wswork
      POSTGRES_PASSWORD: wswork123
```

Comandos úteis:

```bash
docker-compose up -d        # subir em background
docker-compose down         # parar e remover containers
docker-compose down -v      # parar e apagar volumes (reset do banco)
docker-compose logs -f      # acompanhar logs
```

---

## 👤 Autor

Desenvolvido por **Otávio Melo** como teste técnico para a WS Work — 2026.
