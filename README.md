## Autor

- **Aluno:** Ryan dos Santos
- **Curso:** Ciência da Computação
- **Instituição:** UNESPAR
- **Disciplina:** Programação Orientada a Objetos
- **Turma:** 2º ano
- **Período:** 4º bimestre — 2026

# SistemaHotel — API REST

> Trabalho de Programação Orientada a Objetos — 4º Bimestre | UNESPAR

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.1.3-6DB33F)
![Maven](https://img.shields.io/badge/Maven-C71A36)
![API](https://img.shields.io/badge/API-REST-blue)
![Status](https://img.shields.io/badge/Implementação-Concluída-success)

## 1. Sobre o projeto

O SistemaHotel é um projeto acadêmico desenvolvido em Java
com Spring Boot, cujo objetivo é implementar uma API REST
para o gerenciamento de quartos de um hotel.

O projeto reutiliza as entidades desenvolvidas anteriormente
na disciplina de Programação Orientada a Objetos, adaptando
a aplicação original para uma arquitetura em camadas,
com comunicação por HTTP e JSON.

Os dados são armazenados em memória utilizando Collections,
sem a necessidade de um banco de dados nesta etapa.

## 2. Tecnologias utilizadas

| Tecnologia | Finalidade |
| --- | --- |
| Java 21 | Linguagem de programação |
| Spring Boot 4.1.3 | Configuração e execução da aplicação |
| Spring Web MVC | Desenvolvimento da API REST |
| Maven | Gerenciamento de dependências |
| Jackson | Conversão entre objetos Java e JSON |
| Apache Tomcat | Servidor HTTP embutido |
| Collections | Armazenamento de dados em memória |
| Stream API | Consulta e filtragem de dados |
| Predicate | Composição de filtros |
| Strategy | Estratégias de cálculo de tarifas |
| IntelliJ IDEA | Ambiente de desenvolvimento |
| Git e GitHub | Controle de versão |

## 3. Funcionalidades implementadas

### CRUD de quartos

- [x] Cadastrar quartos.
- [x] Listar todos os quartos.
- [x] Buscar quartos pelo ID.
- [x] Atualizar informações de um quarto.
- [x] Excluir quartos.
- [x] Gerar identificadores automaticamente.
- [x] Retornar respostas em formato JSON.

### Consultas e filtros

- [x] Filtrar quartos por tipo.
- [x] Consultar quartos disponíveis.
- [x] Filtrar quartos pelo valor máximo da diária.
- [x] Filtrar quartos pela disponibilidade.
- [x] Combinar filtros utilizando Stream e Predicate.

### Design Pattern Strategy

- [x] Interface para cálculo de preços.
- [x] Estratégia de tarifa normal.
- [x] Estratégia de tarifa promocional.
- [x] Seleção da estratégia por parâmetro HTTP.
- [x] Validação da quantidade de dias.
- [x] Tratamento de quartos inexistentes.

### Recursos do Spring Boot

- [x] Injeção de dependência pelo construtor.
- [x] Inversão de Controle (IoC).
- [x] Gerenciamento de Beans.
- [x] Auto-configuração.
- [x] Servidor HTTP embutido.
- [x] Serialização e desserialização JSON.
- [x] Tratamento de respostas HTTP com ResponseEntity.

## 4. Arquitetura do sistema

O projeto utiliza uma arquitetura em camadas, separando
o recebimento das requisições HTTP, as regras de negócio
e as entidades do domínio.

```mermaid
flowchart TD
    A[Cliente HTTP] -->|Requisição HTTP / JSON| B[Controller]
    B --> C[QuartoService]
    C --> D[Collection em memória]
    D --> E[Quarto]
    C --> F[Interface Preco]
    F --> G[PrecoNormal]
    F --> H[PrecoPromo]
```

| Camada | Responsabilidade |
| --- | --- |
| Controller | Receber requisições e retornar respostas HTTP |
| Service | Executar as regras de negócio |
| Model | Representar entidades e enums |
| Strategy | Definir estratégias de cálculo de preços |
| Utils | Disponibilizar filtros e comparadores auxiliares |
| Collection | Armazenar os quartos em memória |

O QuartoController recebe uma instância de QuartoService
por meio da injeção de dependência realizada pelo Spring.

Não é necessário criar manualmente uma instância do
serviço dentro do Controller.

## 5. Estrutura do projeto

Estrutura principal dos arquivos:

```text
Sistema_Hotel_integrado/
├── README.md
├── pom.xml
├── requisicoes.http
└── src/
    └── main/
        ├── java/br/edu/unespar/hotel/
        │   ├── HotelApiApplication.java
        │   ├── app/
        │   │   └── Main.java
        │   ├── controller/
        │   │   ├── QuartoController.java
        │   │   └── TesteController.java
        │   ├── service/
        │   │   └── QuartoService.java
        │   ├── model/
        │   │   ├── Quarto.java
        │   │   ├── Hotel.java
        │   │   ├── Hospede.java
        │   │   ├── Reserva.java
        │   │   ├── Tipo.java
        │   │   ├── Disponibilidade.java
        │   │   ├── TiposTarifa.java
        │   │   ├── TipoHospede.java
        │   │   ├── FormaPagamento.java
        │   │   └── StatusReserva.java
        │   ├── strategy/
        │   │   ├── Preco.java
        │   │   ├── PrecoNormal.java
        │   │   └── PrecoPromo.java
        │   └── utils/
        │       ├── ComparadorPorNumero.java
        │       ├── ComparadorPorPreco.java
        │       └── FiltroPorDisponibilidade.java
        └── resources/
            └── application.properties
```

## 6. Como executar

### Pré-requisitos

- JDK 21.
- Apache Maven.
- Git.
- Uma IDE Java, como IntelliJ IDEA ou Eclipse (opcional).

### Clonar o repositório

```bash
git clone https://github.com/RyanSantr/Sistema_Hotel_integrado.git
cd Sistema_Hotel_integrado
```

### Compilar o projeto

```bash
mvn clean compile
```

### Executar a aplicação

```bash
mvn spring-boot:run
```

Também é possível abrir o projeto no IntelliJ IDEA,
importar as dependências Maven e executar diretamente
a classe:

```text
HotelApiApplication.java
```

O servidor será iniciado no endereço:

```text
http://localhost:8080
```

Para verificar o funcionamento:

```http
GET http://localhost:8080/teste
```

Resposta esperada:

```text
SistemaHotel funcionando
```

## 7. Endpoints da API

### Endpoints iniciais

| Método | Endpoint | Descrição |
| --- | --- | --- |
| GET | `/teste` | Verificar funcionamento da aplicação |
| GET | `/quarto` | Demonstrar conversão de objeto Java em JSON |

### CRUD

| Método | Endpoint | Descrição |
| --- | --- | --- |
| GET | `/quartos` | Listar todos os quartos |
| GET | `/quartos/{id}` | Buscar quarto pelo ID |
| POST | `/quartos` | Cadastrar um quarto |
| PUT | `/quartos/{id}` | Atualizar um quarto |
| DELETE | `/quartos/{id}` | Excluir um quarto |

### Consultas e filtros

| Método | Endpoint | Descrição |
| --- | --- | --- |
| GET | `/quartos/tipo?tipo=DUPLO` | Filtrar por tipo |
| GET | `/quartos/disponiveis` | Listar quartos disponíveis |
| GET | `/quartos/consulta` | Realizar consultas com filtros opcionais |
| GET | `/quartos/{id}/preco` | Calcular o valor da hospedagem |

## 8. Exemplos de requisições

### Listar quartos

```http
GET http://localhost:8080/quartos
```

Inicialmente, o sistema possui dois quartos cadastrados.

```json
[
  {
    "id": 1,
    "numero": 101,
    "valorDiaria": 180.0,
    "tipo": "SIMPLES",
    "disponibilidade": "DISPONIVEL"
  },
  {
    "id": 2,
    "numero": 102,
    "valorDiaria": 250.0,
    "tipo": "DUPLO",
    "disponibilidade": "DISPONIVEL"
  }
]
```

### Cadastrar quarto

```http
POST http://localhost:8080/quartos
Content-Type: application/json
```

Corpo da requisição:

```json
{
  "numero": 201,
  "valorDiaria": 450.0,
  "tipo": "COBERTURA",
  "disponibilidade": "DISPONIVEL"
}
```

Status esperado: `201 Created`.

O ID é gerado automaticamente pelo serviço.

### Buscar quarto por ID

```http
GET http://localhost:8080/quartos/1
```

Status esperado: `200 OK`.

Caso o quarto não exista: `404 Not Found`.

### Atualizar quarto

```http
PUT http://localhost:8080/quartos/1
Content-Type: application/json
```

```json
{
  "numero": 101,
  "valorDiaria": 220.0,
  "tipo": "DUPLO",
  "disponibilidade": "OCUPADO"
}
```

Status esperado: `200 OK`.

Caso o quarto não exista: `404 Not Found`.

### Excluir quarto

```http
DELETE http://localhost:8080/quartos/3
```

Status esperado: `204 No Content`.

Caso o quarto não exista: `404 Not Found`.

## 9. Tipos de quarto e disponibilidade

### Tipos de quarto

| Tipo |
| --- |
| SIMPLES |
| DUPLO |
| SUITE |
| COBERTURA |
| SUPER_PREMIUM |

### Disponibilidade

| Disponibilidade | Descrição |
| --- | --- |
| DISPONIVEL | Quarto disponível para utilização |
| OCUPADO | Quarto ocupado |
| MANUTENCAO | Quarto em manutenção |

Por padrão, um novo quarto possui disponibilidade
DISPONIVEL quando esse campo não é informado.

## 10. Desafio 58 — Disponibilidade

O endpoint abaixo retorna somente os quartos que possuem
disponibilidade igual a DISPONIVEL.

```http
GET http://localhost:8080/quartos/disponiveis
```

A filtragem é realizada utilizando Stream API.

```java
return quartos.stream()
        .filter(q -> q.getDisponibilidade() ==
                Disponibilidade.DISPONIVEL)
        .toList();
```

## 11. Desafio 59 — Filtros combinados

O endpoint de consulta permite utilizar três parâmetros
opcionais.

| Parâmetro | Descrição |
| --- | --- |
| tipo | Tipo do quarto |
| valorMaximo | Valor máximo da diária |
| disponibilidade | Estado de disponibilidade |

### Filtrar por tipo

```http
GET http://localhost:8080/quartos/consulta?tipo=DUPLO
```

### Filtrar pelo valor máximo

```http
GET http://localhost:8080/quartos/consulta?valorMaximo=300
```

### Filtrar por disponibilidade

```http
GET http://localhost:8080/quartos/consulta?disponibilidade=DISPONIVEL
```

### Combinar todos os filtros

```http
GET http://localhost:8080/quartos/consulta?tipo=DUPLO&valorMaximo=300&disponibilidade=DISPONIVEL
```

Os critérios são combinados utilizando Predicate.and()
e aplicados à coleção por meio de Stream.filter().

Caso nenhum parâmetro seja informado, todos os quartos
serão retornados.

Caso nenhum quarto satisfaça os critérios, será retornada
uma lista JSON vazia.

## 12. Desafio 60 — Design Pattern Strategy

O padrão Strategy foi utilizado para separar diferentes
formas de calcular o valor de uma hospedagem.

```mermaid
classDiagram
    class Preco {
        <<interface>>
        +calcular(Quarto quarto, int dias) double
    }

    class PrecoNormal {
        +calcular(Quarto quarto, int dias) double
    }

    class PrecoPromo {
        +calcular(Quarto quarto, int dias) double
    }

    Preco <|.. PrecoNormal
    Preco <|.. PrecoPromo
    QuartoService --> Preco
```

### Interface Preco

```java
public interface Preco {

    double calcular(Quarto quarto, int dias);
}
```

### Tarifa normal

```java
return quarto.getValorDiaria() * dias;
```

### Tarifa promocional

A tarifa promocional aplica um desconto de 10% sobre
o valor total da hospedagem.

```java
return quarto.getValorDiaria() * dias * 0.90;
```

### Requisições

Tarifa normal:

```http
GET http://localhost:8080/quartos/1/preco?dias=5&tipoTarifa=NORMAL
```

Tarifa promocional:

```http
GET http://localhost:8080/quartos/1/preco?dias=5&tipoTarifa=PROMOCIONAL
```

Considerando uma diária de R$ 180,00:

| Tarifa | Dias | Valor total |
| --- | --- | --- |
| NORMAL | 5 | R$ 900,00 |
| PROMOCIONAL | 5 | R$ 810,00 |

O serviço também verifica se o quarto existe e se a
quantidade de dias é maior que zero.

## 13. Status HTTP

| Código | Significado | Aplicação |
| --- | --- | --- |
| 200 | OK | Consulta ou atualização bem-sucedida |
| 201 | Created | Quarto cadastrado |
| 204 | No Content | Quarto excluído |
| 400 | Bad Request | Parâmetro inválido ou quantidade de dias inválida |
| 404 | Not Found | Quarto inexistente |
| 500 | Internal Server Error | Falha interna inesperada |

Os retornos do CRUD são organizados utilizando
ResponseEntity.

As exceções relacionadas ao cálculo das tarifas são
tratadas utilizando ResponseStatusException.

## 14. Testes da API

O projeto possui um arquivo denominado:

```text
requisicoes.http
```

Esse arquivo contém requisições para verificar:

- Inicialização da aplicação.
- Cadastro de quartos.
- Listagem e busca por ID.
- Atualização.
- Exclusão.
- Filtros por tipo.
- Disponibilidade.
- Filtros combinados.
- Tarifa normal e promocional.
- Parâmetros inválidos.
- Quartos inexistentes.

As requisições podem ser executadas utilizando o
HTTP Client do IntelliJ IDEA ou adaptadas para
Postman, Insomnia e outras ferramentas HTTP.

Recomenda-se iniciar uma nova execução da aplicação
e realizar os testes na ordem apresentada no arquivo.

## 15. Armazenamento dos dados

Os quartos são armazenados em uma coleção do tipo:

```java
private final List<Quarto> quartos = new ArrayList<>();
```

Não existe persistência em banco de dados nesta versão.

Quando a aplicação é encerrada, os dados cadastrados
durante sua execução são perdidos. Ao iniciar novamente,
os quartos de exemplo são recriados.

Essa abordagem segue a proposta do trabalho, que tem
como objetivo compreender Spring Boot e APIs REST antes
da introdução de mecanismos de persistência.

## 16. Possíveis evoluções futuras

- Integração com banco de dados.
- Implementação da camada Repository.
- Utilização do Spring Data JPA.
- CRUD de hóspedes e reservas.
- Validação de dados de entrada.
- Documentação com Swagger/OpenAPI.
- Implementação de testes automatizados.
- Autenticação e autorização.

Essas funcionalidades não fazem parte do escopo
obrigatório desta atividade.

## 17. Referências

- [Documentação do Spring Boot](https://docs.spring.io/spring-boot/)
- [Documentação do Spring Framework](https://docs.spring.io/spring-framework/reference/)
- [Documentação do Java](https://docs.oracle.com/en/java/)
- [Apache Maven](https://maven.apache.org/)
- [Spring Initializr](https://start.spring.io/)
- [Material da disciplina](https://github.com/biazottoj/unespar-2026-1/tree/main/programacao%20orientada%20a%20objetos/codigos)

---

---

Projeto acadêmico desenvolvido individualmente por
**Ryan dos Santos**, para a disciplina de Programação
Orientada a Objetos — UNESPAR, 2026.
