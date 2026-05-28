# Coupon API

REST API para gerenciamento de cupons de desconto, construída com Spring Boot seguindo os princípios de **Clean Architecture** e **Domain-Driven Design (DDD)**.

---

## Sobre a API

A Coupon API permite criar, consultar e remover cupons de desconto. Cada cupom possui um código de 6 caracteres, um valor de desconto, uma data de expiração e um status que é atualizado automaticamente conforme o ciclo de vida do recurso.

### Funcionalidades

| Operação | Endpoint | Descrição |
|---|---|---|
| Criar cupom | `POST /coupon` | Cria um novo cupom validando código, desconto, descrição e data de expiração |
| Buscar cupom | `GET /coupon/{id}` | Retorna os dados de um cupom pelo seu ID |
| Deletar cupom | `DELETE /coupon/{id}` | Realiza soft delete do cupom |

### Regras de negócio

- **Código**: exatamente 6 caracteres alfanuméricos, convertido para maiúsculas automaticamente
- **Desconto**: valor mínimo de `0.5`
- **Descrição**: obrigatória, máximo de 500 caracteres
- **Data de expiração**: deve ser futura em relação à data de criação
- **Soft delete**: cupons deletados mantêm seu registro com status `DELETED`
- **Status**: calculado dinamicamente — `ACTIVE`, `INACTIVE` (expirado) ou `DELETED`

---

## Tecnologias

- Java 21
- Spring Boot 4
- H2 (banco em memória)
- MapStruct
- Lombok
- SpringDoc OpenAPI (Swagger UI)
- JaCoCo (cobertura de testes)
- SonarQube (análise de qualidade)

---

## Pré-requisitos

- Java 21+
- Maven 3.9+ (ou use o wrapper `./mvnw`)
- Docker e Docker Compose

---

## Executando com Docker

### 1. Gerar o JAR

```bash
./mvnw clean package -DskipTests
```

O arquivo será gerado em `target/CouponApi-0.0.1-SNAPSHOT.jar`.

### 2. Subir a aplicação

```bash
docker compose up coupon-api --build
```

A API estará disponível em `http://localhost:8080`.

> O perfil `docker` é ativado automaticamente pelo `docker-compose.yml`, habilitando o console H2 com acesso remoto.

### Parar os containers

```bash
docker compose down
```

---

## Documentação interativa (Swagger UI)

Com a aplicação rodando, acesse:

```
http://localhost:8080/swagger-ui/index.html
```

---

## Console H2

Disponível apenas com o perfil `docker` ativo:

```
http://localhost:8080/h2-console
```

| Campo | Valor |
|---|---|
| JDBC URL | `jdbc:h2:mem:coupondb` |
| User | `sa` |
| Password | *(vazio)* |

---

## Rodando localmente sem Docker

```bash
./mvnw spring-boot:run
```

---

## Testes

```bash
./mvnw test
```

O relatório de cobertura JaCoCo é gerado em `target/site/jacoco/index.html`.

---

## Análise com SonarQube (opcional)

### 1. Subir o SonarQube

```bash
docker compose up sonarqube
```

Aguarde até o serviço estar disponível em `http://localhost:9000`.

### 2. Configurar o projeto no SonarQube

1. Acesse `http://localhost:9000` e faça login (`admin` / `admin`)
2. Altere a senha no primeiro acesso
3. Crie um projeto local com o nome `CouponApi`
4. Gere um **token de autenticação** e copie-o

### 3. Executar a análise

```bash
./mvnw clean verify sonar:sonar \
  -Dsonar.projectKey=CouponApi \
  -Dsonar.host.url=http://localhost:9000 \
  -Dsonar.token=<seu-token>
```

> O comando `verify` roda os testes e gera o relatório JaCoCo antes da análise, garantindo que a cobertura seja enviada ao Sonar.

---

## Estrutura do projeto

```
src/main/java/com/moaresoliveira/couponapi/
├── application/         # Casos de uso (serviços e interfaces)
├── domain/              # Entidade Coupon, value objects, exceções, repositório (porta)
├── infrastructure/      # Adaptadores de persistência (JPA), Swagger config
└── presentation/        # Controllers, mappers, requests, responses, anotações Swagger
```
