# SistemaHotel — API REST

> Trabalho de Programação Orientada a Objetos — 4º bimestre | UNESPAR

![Java](https://img.shields.io/badge/Java-17%2B-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-planejado-6DB33F)
![Maven](https://img.shields.io/badge/Maven-planejado-C71A36)
![Status](https://img.shields.io/badge/Status-Em%20desenvolvimento-yellow)

## 1. Sobre o projeto

O SistemaHotel é um projeto acadêmico desenvolvido em Java que será adaptado para uma API REST utilizando Spring Boot. O objetivo é reutilizar as entidades das aulas anteriores, implementar o gerenciamento de quartos por HTTP e aplicar os conceitos de orientação a objetos, injeção de dependência, arquitetura em camadas, JSON, Collections, Stream e Predicate.

O projeto original é uma aplicação Java executada pelo console, com armazenamento em memória. Este README registra o estado identificado no ZIP original e funciona como checklist de desenvolvimento da equipe.

**Prazo de entrega:** 30/11/2026, até 23h59 (horário de Brasília).

**Equipe:** individual ou até três integrantes, conforme o enunciado.

## 2. Tecnologias

| Tecnologia | Finalidade | Situação |
| --- | --- | --- |
| Java 17+ (projeto original configurado para Java 21) | Linguagem principal | Existente |
| Collections, Stream, Predicate | Armazenamento e filtragem | Existente |
| Maven | Gerenciamento de dependências e build | A configurar |
| Spring Boot / Spring Web | Aplicação e endpoints HTTP | A configurar |
| Jackson (via Spring Web) | Conversão entre objetos e JSON | A integrar |
| Git / GitHub | Versionamento e entrega | A conferir |
| Postman, Bruno, Insomnia ou curl | Testes HTTP | A realizar |

> A versão de referência do enunciado é Spring Boot 4.1.2; selecionar uma versão estável compatível com o Java utilizado. O walkthrough solicita armazenamento em `List<Quarto>`, sem banco de dados nesta etapa.

## 3. Checklist de desenvolvimento

Legenda: `[x]` indica código identificado no ZIP; `[ ]` indica pendência ou item ainda não verificado. Marcar testes como concluídos somente após executá-los.

### Etapa 1 — Reaproveitamento do código existente

- [x] Classe `Quarto` com número, valor da diária, tipo e disponibilidade.
- [x] Classe `Hotel` com lista de quartos e reservas.
- [x] Classes `Hospede` e `Reserva`.
- [x] Enum `Tipo` (`SIMPLES`, `DUPLO`, `SUITE`, `COBERTURA`, `SUPER_PREMIUM`).
- [x] Enum `Disponibilidade` (`DISPONIVEL`, `OCUPADO`, `MANUTENCAO`).
- [x] Enums `FormaPagamento`, `StatusReserva` e `TipoHospede`.
- [x] Comparadores de quartos por número e preço.
- [x] `FiltroPorDisponibilidade` utilizando `Predicate<Quarto>`.
- [x] Método `Hotel.filtrar()` utilizando Stream e Predicate.
- [x] Exemplo de filtro combinado por tipo e diária na classe `Main`.
- [ ] Adaptar as classes existentes à estrutura do Spring Boot.

### Etapa 2 — Configuração do Spring Boot

- [ ] Gerar ou configurar projeto Maven pelo [Spring Initializr](https://start.spring.io/).
- [ ] Configurar `pom.xml`, Java 17 ou superior e dependência Spring Web.
- [ ] Configurar Group `br.edu.unespar`, Artifact `hotel-api` e empacotamento JAR, conforme o roteiro.
- [ ] Migrar os arquivos para `src/main/java/br/edu/unespar/hotel/`.
- [ ] Revisar o `module-info.java` original (removê-lo se a migração utilizar classpath convencional).
- [ ] Criar `HotelApiApplication` com `@SpringBootApplication`.
- [ ] Criar `src/main/resources/application.properties`.
- [ ] Inicializar a aplicação na porta 8080.
- [ ] Criar `TesteController` e testar `GET /teste`.
- [ ] Implementar o exemplo `GET /quarto` para verificar a serialização JSON.

### Etapa 3 — Model e Service

- [ ] Adicionar o atributo `Long id` à classe `Quarto`.
- [ ] Adicionar construtor sem argumentos e adaptar os construtores existentes.
- [ ] Adicionar `getId()`, `setId()`, `setTipo()` e `setDisponibilidade()`.
- [ ] Preservar os tipos de quarto e a disponibilidade existentes.
- [ ] Criar `QuartoService` com `@Service`.
- [ ] Organizar o armazenamento em memória utilizando `List<Quarto>` (reaproveitar a coleção de `Hotel` ou centralizá-la no service, sem duplicar o estado).
- [ ] Gerar IDs únicos para os quartos cadastrados.
- [ ] Inicializar quartos de exemplo.
- [ ] Implementar `listar()`.
- [ ] Implementar `buscarPorId(Long id)`.
- [ ] Implementar `adicionar(Quarto quarto)`.
- [ ] Implementar `atualizar(Long id, Quarto novosDados)`.
- [ ] Implementar `remover(Long id)`.
- [ ] Implementar `buscarPorTipo(Tipo tipo)` utilizando Stream e Lambda/Predicate.

### Etapa 4 — Controller e CRUD obrigatório

- [ ] Criar `QuartoController` com `@RestController`.
- [ ] Definir `@RequestMapping("/quartos")`.
- [ ] Injetar `QuartoService` pelo construtor, sem instanciá-lo com `new`.
- [ ] Implementar `GET /quartos` — listar quartos.
- [ ] Implementar `GET /quartos/{id}` — buscar por ID.
- [ ] Implementar `POST /quartos` — cadastrar quarto com `@RequestBody`.
- [ ] Implementar `PUT /quartos/{id}` — atualizar quarto.
- [ ] Implementar `DELETE /quartos/{id}` — excluir quarto.
- [ ] Implementar `GET /quartos/tipo?tipo=DUPLO` — filtro com `@RequestParam`.
- [ ] Conferir que as regras de negócio estão no Service, não no Controller.

> Os cinco endpoints do CRUD e pelo menos um endpoint de consulta/filtro constituem o mínimo exigido para a entrega prática.

### Etapa 5 — Validação e respostas HTTP (melhorias recomendadas)

- [ ] Validar número de quarto positivo, diária positiva e campos obrigatórios.
- [ ] Verificar duplicidade de número de quarto.
- [ ] Retornar `200 OK` em consultas e atualizações bem-sucedidas.
- [ ] Retornar `201 Created` no cadastro.
- [ ] Retornar `204 No Content` na exclusão bem-sucedida.
- [ ] Retornar `400 Bad Request` para entradas inválidas.
- [ ] Retornar `404 Not Found` para IDs inexistentes.
- [ ] Tratar falhas inesperadas adequadamente (`500 Internal Server Error`).

### Etapa 6 — Desafios do enunciado

Os itens abaixo são apresentados como desafios, além dos requisitos mínimos de entrega.

#### 6.1 — Disponibilidade

- [x] Enum `Disponibilidade` criado.
- [x] Atributo `disponibilidade` existente em `Quarto`.
- [x] Filtro de disponibilidade implementado como Predicate no projeto original.
- [ ] Integrar o filtro ao `QuartoService`.
- [ ] Criar `GET /quartos/disponiveis`.
- [ ] Testar retorno exclusivo de quartos disponíveis.

#### 6.2 — Filtros combinados

- [x] Base de filtragem com Stream e Predicate existente em `Hotel`.
- [ ] Implementar `GET /quartos/consulta`.
- [ ] Aceitar parâmetro opcional `tipo`.
- [ ] Aceitar parâmetro opcional `valorMaximo`.
- [ ] Aceitar parâmetro opcional `disponibilidade`.
- [ ] Combinar os critérios com `Predicate` e `Stream`.
- [ ] Testar filtros isolados, combinados e sem parâmetros.

#### 6.3 — Design Pattern Strategy

- [ ] Criar interface `EstrategiaPreco`.
- [ ] Implementar `PrecoNormal`.
- [ ] Implementar `PrecoPromocional`.
- [ ] Definir como a estratégia será selecionada pelo parâmetro `tipoTarifa`.
- [ ] Definir a regra de desconto promocional (o enunciado não fixa um percentual).
- [ ] Criar `GET /quartos/{id}/preco` com `dias` e `tipoTarifa`.
- [ ] Testar tarifa normal e promocional, dias inválidos e IDs inexistentes.

### Etapa 7 — Testes da API

- [ ] Compilar o projeto sem erros.
- [ ] Iniciar o servidor Spring Boot.
- [ ] Testar `GET /teste` e `GET /quarto`.
- [ ] Testar listagem e busca por ID.
- [ ] Cadastrar um quarto via POST e conferir seu ID na resposta.
- [ ] Atualizar o quarto criado via PUT e confirmar com GET.
- [ ] Excluir o quarto via DELETE e verificar sua ausência.
- [ ] Testar filtro por tipo.
- [ ] Testar entradas inválidas e IDs inexistentes.
- [ ] Testar os endpoints dos desafios que forem implementados.
- [ ] Executar os testes automatizados, caso sejam adicionados.

### Etapa 8 — Parte teórica (documento separado)

A conclusão do relatório não pôde ser verificada no ZIP enviado. Marcar os itens conforme a revisão do documento da equipe.

- [ ] Spring Framework: problema resolvido, IoC, DI e Beans.
- [ ] Spring Boot: diferença para Spring, starters, auto-configuração, servidor embutido e aplicações standalone.
- [ ] API e REST: recursos, endpoints, requisições, respostas, HTTP e JSON.
- [ ] Métodos HTTP e relação com CRUD.
- [ ] Status HTTP 200, 201, 204, 400, 404 e 500, com exemplos do SistemaHotel.
- [ ] JSON e biblioteca Jackson.
- [ ] Explicar as 11 anotações solicitadas: `@SpringBootApplication`, `@RestController`, `@RequestMapping`, `@GetMapping`, `@PostMapping`, `@PutMapping`, `@DeleteMapping`, `@PathVariable`, `@RequestParam`, `@RequestBody`, `@Service`.
- [ ] Tabela com responsabilidades de Controller, Service e Repository.
- [ ] Diferenciar IoC e DI e explicar a injeção de `QuartoService`.
- [ ] Explicar por que não é necessário instalar Tomcat manualmente.
- [ ] Explicar auto-configuração e identificar pelo menos duas configurações automáticas no projeto.
- [ ] Revisar e finalizar o documento com as respostas.

### Etapa 9 — Entrega

- [ ] Atualizar este README com o estado final e os integrantes.
- [ ] Adicionar `.gitignore` para arquivos compilados e configurações locais desnecessárias (`bin/`, `target/`, etc.).
- [ ] Confirmar que o código atualizado está no GitHub.
- [ ] Conferir se o professor possui acesso ao repositório.
- [ ] Verificar se o repositório pode ser clonado e executado.
- [ ] Finalizar o documento teórico.
- [ ] Enviar o documento e o link do repositório conforme as instruções do [Google Forms](https://forms.gle/cACBL5SdjMiy85Fz8).
- [ ] Confirmar o envio até 30/11/2026, às 23h59.

## 4. Arquitetura planejada

```mermaid
flowchart TD
    A[Cliente HTTP] -->|HTTP / JSON| B[QuartoController]
    B --> C[QuartoService]
    C --> D[Collection em memória]
    D --> E[Quarto]
```

| Camada | Responsabilidade |
| --- | --- |
| Controller | Receber requisições e retornar respostas HTTP. |
| Service | Aplicar regras de negócio e operações sobre quartos. |
| Model | Representar entidades e enums do domínio. |
| Collection | Armazenar os dados em memória nesta etapa. |
| Repository | Camada de persistência prevista para uma evolução futura. |

### Estrutura atual (resumida)

```text
SistemaHotel/
├── src/
│   ├── app/Main.java
│   ├── controller/          # vazio
│   ├── model/               # entidades e enums
│   ├── utils/               # comparadores e filtro
│   ├── view/                # vazio
│   └── module-info.java
└── bin/                     # classes compiladas
```

### Estrutura proposta após a migração

```text
SistemaHotel/
├── pom.xml
├── mvnw
├── mvnw.cmd
├── .gitignore
├── README.md
└── src/
    ├── main/
    │   ├── java/br/edu/unespar/hotel/
    │   │   ├── HotelApiApplication.java
    │   │   ├── controller/
    │   │   │   ├── TesteController.java
    │   │   │   └── QuartoController.java
    │   │   ├── service/QuartoService.java
    │   │   ├── model/            # entidades e enums existentes
    │   │   ├── utils/            # filtros e comparadores existentes
    │   │   └── strategy/         # desafio Strategy
    │   └── resources/application.properties
    └── test/java/                # testes, se adicionados
```

## 5. Endpoints planejados

URL base: `http://localhost:8080`

| Método | Endpoint | Finalidade | Categoria | Status |
| --- | --- | --- | --- | --- |
| GET | `/teste` | Verificar inicialização | Walkthrough | Pendente |
| GET | `/quarto` | Exemplo de resposta JSON | Walkthrough | Pendente |
| GET | `/quartos` | Listar quartos | Obrigatório | Pendente |
| GET | `/quartos/{id}` | Buscar quarto | Obrigatório | Pendente |
| POST | `/quartos` | Cadastrar quarto | Obrigatório | Pendente |
| PUT | `/quartos/{id}` | Atualizar quarto | Obrigatório | Pendente |
| DELETE | `/quartos/{id}` | Excluir quarto | Obrigatório | Pendente |
| GET | `/quartos/tipo?tipo=DUPLO` | Filtrar por tipo | Filtro obrigatório | Pendente |
| GET | `/quartos/disponiveis` | Listar disponíveis | Desafio | Pendente |
| GET | `/quartos/consulta` | Combinar filtros | Desafio | Pendente |
| GET | `/quartos/{id}/preco` | Calcular tarifa | Desafio | Pendente |

### Exemplos de requisições (após implementação)

Cadastro: `POST /quartos` — header `Content-Type: application/json`.

```json
{
  "numero": 201,
  "valorDiaria": 450.0,
  "tipo": "COBERTURA",
  "disponibilidade": "DISPONIVEL"
}
```

Atualização: `PUT /quartos/1` (substituir `1` pelo ID real).

```json
{
  "numero": 101,
  "valorDiaria": 220.0,
  "tipo": "DUPLO",
  "disponibilidade": "DISPONIVEL"
}
```

Consultas previstas:

```http
GET /quartos/tipo?tipo=DUPLO
GET /quartos/disponiveis
GET /quartos/consulta?tipo=DUPLO&valorMaximo=300&disponibilidade=DISPONIVEL
GET /quartos/1/preco?dias=5&tipoTarifa=PROMOCIONAL
```

## 6. Como executar

### Versão original

Importar o projeto Java em uma IDE, configurar o JDK 21 (versão indicada no `.classpath`) e executar `br.edu.unespar.hotel.app`. A versão original demonstra a filtragem de quartos no console; ainda não disponibiliza HTTP.

### Versão Spring Boot (após a migração)

Na raiz do projeto, onde estará o `pom.xml`:

**Windows (PowerShell)**

```powershell
.\mvnw.cmd spring-boot:run
```

**Linux/macOS**

```bash
./mvnw spring-boot:run
```

Se o Maven estiver instalado e o wrapper não estiver disponível, utilizar `mvn spring-boot:run`.

Também será possível executar `HotelApiApplication` diretamente no IntelliJ IDEA ou Eclipse. Depois de implementar os endpoints, acessar `http://localhost:8080/teste` e `http://localhost:8080/quartos`.

## 7. Evoluções futuras (fora do mínimo exigido)

- [ ] Adicionar persistência com Repository e banco de dados (por exemplo, SQLite, com configuração compatível, ou outra opção definida pela equipe).
- [ ] Implementar CRUD de hóspedes e reservas, se desejado.
- [ ] Adicionar documentação OpenAPI/Swagger.

> Nesta atividade, os dados são mantidos em memória e são perdidos quando a aplicação é encerrada. As evoluções acima não devem bloquear a entrega do CRUD obrigatório.

## 8. Referências

- [Material da disciplina — códigos Java](https://github.com/biazottoj/unespar-2026-1/tree/main/programacao%20orientada%20a%20objetos/codigos)
- [Spring Initializr](https://start.spring.io/)
- [Documentação do Spring Boot](https://docs.spring.io/spring-boot/)
- [Apache Maven](https://maven.apache.org/)

---

Projeto acadêmico — Programação Orientada a Objetos, UNESPAR.
