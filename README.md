# SkyCare API

API REST desenvolvida em Java com Spring Boot para a Global Solution FIAP 2026/1.

A proposta do projeto é criar um painel ambiental inteligente que mostra qualidade do ar, temperatura, índice UV, risco climático e recomenda cuidados ao usuário antes de sair na rua.

A solução utiliza o conceito de dados vindos de satélites ambientais e APIs meteorológicas, conectando a economia espacial a um problema real da Terra: a prevenção de riscos ambientais no cotidiano.

## Integrantes

| Nome | RM |
|---|---:|
| Caio Felipe Silva | 564615 |
| Davi Tagawa Schincaglia Lima Lemos | 563457 |
| Luis Guilherme Borges Silva | 566548 |
| Leonardo Zerbinatti de Sales | 562992 |
| Vinícius Luis Exposito Morassi Garcia | 563340 |

## Problema

A previsão do tempo tradicional apresenta dados separados, como temperatura ou chance de chuva. Porém, no dia a dia, a decisão de sair de casa pode depender da combinação de vários fatores ambientais, como calor intenso, índice UV elevado, baixa qualidade do ar e risco de chuva forte.

## Solução

A SkyCare centraliza dados ambientais, registra leituras por cidade e calcula um nível de risco climático. Depois disso, a API gera uma recomendação simples para o usuário, como usar protetor solar, se hidratar, evitar esforço físico ou evitar sair em situações críticas.

## Relação com a Global Solution

O tema geral da Global Solution envolve economia espacial e uso de tecnologia espacial para resolver problemas reais. O projeto se conecta ao tema porque utiliza a ideia de observação da Terra por satélites ambientais e integração com APIs meteorológicas para transformar dados climáticos em uma recomendação útil.

## Funcionalidades

- Cadastro e login de usuários
- Autenticação com JWT
- CRUD de cidades monitoradas
- CRUD de sensores ambientais
- CRUD de leituras ambientais
- Cálculo de risco climático
- Geração de recomendações de cuidado
- Validação dos dados de entrada
- Tratamento padronizado de erros
- Documentação Swagger/OpenAPI
- Banco H2 para execução local
- HATEOAS nos retornos principais

## Tecnologias utilizadas

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- Spring Security
- JWT
- Spring Validation
- Spring HATEOAS
- Lombok
- H2 Database
- Swagger/OpenAPI
- Maven

## Modelagem

Entidades principais:

- Usuario
- Cidade
- SensorBase
- SensorAmbiental
- LeituraAmbiental
- RiscoClimatico
- Recomendacao

Recursos técnicos atendidos:

- Herança: `SensorBase` e `SensorAmbiental`
- Embedded: `Coordenadas` e `DadosClimaticos`
- Chave composta: `RiscoId`
- Múltiplas tabelas
- Relacionamentos entre entidades
- DTOs com Java Records
- JpaRepository
- Spring Security com JWT

## Arquitetura do projeto

O projeto está organizado em camadas:

```text
controller
service
repository
domain
dto
security
config
exception
```

Fluxo principal:

```text
Cliente HTTP -> Controller -> Service -> Repository -> Banco de Dados
```

## Como rodar o projeto

Pré-requisitos:

- Java 17
- Maven

Entre na pasta do projeto:

```bash
cd skycare-api
```

Execute:

```bash
mvn spring-boot:run
```

Depois acesse:

```text
http://localhost:8080/swagger-ui.html
```

## Banco H2

Acesse:

```text
http://localhost:8080/h2-console
```

Configuração:

```text
JDBC URL: jdbc:h2:mem:skycare
User: sa
Password:
```

As tabelas esperadas são:

```text
TB_CIDADE
TB_LEITURA_AMBIENTAL
TB_RECOMENDACAO
TB_RISCO_CLIMATICO
TB_SENSOR
TB_USUARIO
TB_USUARIO_ROLE
```

## Usuário inicial

```text
E-mail: davi@skycare.com
Senha: 123456
```

## Como testar no Swagger

1. Abra:

```text
http://localhost:8080/swagger-ui.html
```

2. Faça login:

```http
POST /auth/login
```

Body:

```json
{
  "email": "davi@skycare.com",
  "senha": "123456"
}
```

3. Copie o token retornado.

4. Clique no botão **Authorize** no topo do Swagger.

5. Cole o token. Se o Swagger já estiver configurado como Bearer, cole somente o token, sem escrever Bearer antes.

6. Teste os endpoints:

```text
GET /cidades
GET /sensores
GET /leituras
POST /leituras
GET /riscos/1
GET /recomendacoes/1
```

## Atenção sobre erro 403

Se aparecer erro 403, não significa que o projeto está quebrado. Esse erro indica que o endpoint está protegido e o Swagger não enviou o token JWT.

Correção:

1. Fazer login em `/auth/login`
2. Copiar o token
3. Clicar em Authorize
4. Colar o token
5. Testar novamente

## Endpoints principais

| Método | Endpoint | Descrição |
|---|---|---|
| POST | /auth/register | Cadastra usuário |
| POST | /auth/login | Gera token JWT |
| GET | /cidades | Lista cidades |
| POST | /cidades | Cadastra cidade |
| PUT | /cidades/{id} | Atualiza cidade |
| DELETE | /cidades/{id} | Remove cidade |
| GET | /sensores | Lista sensores |
| POST | /sensores | Cadastra sensor |
| GET | /leituras | Lista leituras ambientais |
| POST | /leituras | Cadastra leitura ambiental |
| GET | /riscos/{leituraId} | Calcula risco climático |
| GET | /recomendacoes/{leituraId} | Gera recomendação |

## Exemplo de leitura ambiental

```json
{
  "cidadeId": 1,
  "sensorId": 1,
  "temperatura": 35.2,
  "qualidadeAr": 152,
  "indiceUv": 10.5,
  "umidade": 64,
  "probabilidadeChuva": 70
}
```

## Links da entrega

Preencher antes de enviar no portal:

- Link do GitHub: COLE_AQUI
- Link do deploy, se houver: COLE_AQUI
- Link do vídeo de apresentação: COLE_AQUI
- Link do vídeo pitch: COLE_AQUI
- Link do Swagger público, se houver deploy: COLE_AQUI
