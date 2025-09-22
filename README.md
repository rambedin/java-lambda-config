# Lambda de Configuração em Java

Projeto em **Java 11** utilizando **Spring Boot** com **arquitetura
hexagonal (ports & adapters)** para gerenciar configurações de sistema
através de chaves, valores e modelos.

## Tecnologias utilizadas

-   Java 11
-   Spring Boot 2.4.9
-   Spring Data JPA (MySQL / H2 para testes)
-   Spring Security (JWT + hierarquia de roles)
-   Lombok
-   Hibernate Validator
-   Actuator + Prometheus (métricas)
-   Log4j2

##  Arquitetura

O projeto segue **arquitetura hexagonal (ports & adapters)**:

    src/main/java
     └── br/com/sistema
         ├── adapter
         │   ├── inbound/web        # Controllers + DTOs + Mappers
         │   └── outbound/jpa       # Entities + Repositories
         ├── application            # Services, Ports, Configurações
         └── domain                 # Modelos e Enums do domínio

-   **Domain** → Regras de negócio (models, enums).\
-   **Application** → Casos de uso (ports + services).\
-   **Adapters** →
    -   *Inbound*: REST Controllers + mappers.\
    -   *Outbound*: JPA (entities + repositories).

## Fluxo básico

1.  **Controller** recebe o request (DTO).\
2.  **Mapper** converte para entidade de domínio.\
3.  **UseCase** aplica regras de negócio.\
4.  **Repository JPA** persiste no banco.

##  Configuração

### Banco de dados

Por padrão, o projeto usa **MySQL** (pode alternar para H2).

`application.properties`:

``` properties
spring.datasource.url=jdbc:mysql://localhost:3306/gerenciadorconfig?useUnicode=true&characterEncoding=UTF-8&serverTimezone=America/Sao_Paulo
spring.datasource.username=root
spring.datasource.password=senha
spring.jpa.hibernate.ddl-auto=update
spring.jpa.database-platform=org.hibernate.dialect.MySQL8Dialect
```

### Segurança

-   **JWT Authentication** com filtro customizado
    (`AuthenticationJwtFilter`).\

-   **Hierarquia de roles**:

        GRUPO_ADMINISTRADOR > GRUPO_ATENDIMENTO
        GRUPO_ATENDIMENTO > GRUPO_GESTOR
        GRUPO_GESTOR > GRUPO_USUARIO_FINAL

### Métricas

Endpoints expostos via Actuator: - `/actuator/health` -
`/actuator/prometheus`

##  Rodando o projeto

``` bash
# Clonar o repositório
git clone https://github.com/seu-usuario/java-lambda-config.git

# Entrar no diretório
cd java-lambda-config

# Build
mvn clean install

# Rodar local
mvn spring-boot:run
```

A API sobe em:\
👉 `http://localhost:8085`

## Exemplos de uso

### Criar uma chave

**POST** `/chave`

``` json
{
  "codigo": "app.disabled",
  "codigo_modelo": 1,
  "nome": "Controla aplicação ativa",
  "descricao": "Controla a aplicação e sua disponibilidade.",
  "ordem_exibicao": 1,
  "tipo": "NUMBER",
  "valor_padrao": "0"
}
```

Resposta:

``` http
201 Created
Location: /chave/app.disabled
```
