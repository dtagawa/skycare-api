# Guia de apresentação

Este guia serve para a apresentação presencial e para organizar a fala do grupo.

## Ordem recomendada

1. Apresentar o problema
2. Apresentar a solução
3. Explicar a ligação com a economia espacial
4. Explicar a arquitetura Java
5. Explicar a modelagem do banco
6. Explicar segurança JWT
7. Demonstrar a API no Swagger
8. Mostrar validação e tratamento de erro
9. Encerrar falando de melhorias futuras

## Divisão sugerida por integrante

### Davi
Apresenta o problema e a solução.  
Fala que a SkyCare ajuda o usuário a decidir se é seguro sair na rua com base em temperatura, qualidade do ar, índice UV, chuva e risco climático.

### Caio
Explica a arquitetura do projeto.  
Fala das camadas controller, service, repository, dto, domain, security, config e exception.

### Luis
Explica a modelagem.  
Fala das entidades Cidade, Sensor, LeituraAmbiental, RiscoClimatico e Recomendacao.  
Destaca herança, Embedded e chave composta.

### Leonardo
Explica segurança e autenticação.  
Fala do Spring Security, login, geração de token JWT e uso do Bearer Token no Swagger.

### Vinícius
Demonstra a API funcionando.  
Mostra login, listagem de cidades, criação de leitura, cálculo de risco e geração de recomendação.

## O que mostrar no Swagger

1. Abrir:
```text
http://localhost:8080/swagger-ui.html
```

2. Fazer login:
```text
POST /auth/login
```

Body:
```json
{
  "email": "davi@skycare.com",
  "senha": "123456"
}
```

3. Copiar o token e clicar em Authorize.

4. Mostrar:
```text
GET /cidades
GET /sensores
GET /leituras
POST /leituras
GET /riscos/{leituraId}
GET /recomendacoes/{leituraId}
```

## Fala curta de abertura

Bom dia, professor. Nosso projeto se chama SkyCare. Ele é uma API REST desenvolvida em Java com Spring Boot para a Global Solution 2026/1. A proposta é usar dados ambientais, como temperatura, qualidade do ar, índice UV e chance de chuva, para calcular um risco climático e recomendar cuidados antes do usuário sair na rua.

## Fala sobre economia espacial

O projeto se conecta ao tema da economia espacial porque utiliza a ideia de observação da Terra. Satélites ambientais e APIs meteorológicas podem fornecer dados úteis para cidades, saúde preventiva, mobilidade e proteção da população. A nossa API transforma esses dados em uma recomendação simples para o usuário.

## Fala sobre arquitetura

A aplicação foi organizada em camadas. Os controllers recebem as requisições, os services concentram as regras de negócio, os repositories acessam o banco de dados e os DTOs controlam a entrada e saída das informações. Essa separação deixa o projeto mais organizado e facilita manutenção.

## Fala sobre modelagem avançada

A modelagem usa múltiplas tabelas e relacionamentos. A entidade SensorAmbiental herda de SensorBase, atendendo ao requisito de herança. A entidade Cidade usa Coordenadas como Embedded. A entidade LeituraAmbiental usa DadosClimaticos como Embedded. A entidade RiscoClimatico usa uma chave composta chamada RiscoId.

## Fala sobre segurança

A API usa Spring Security com JWT. O usuário faz login com e-mail e senha, recebe um token e usa esse token no cabeçalho Authorization como Bearer Token. Assim, os endpoints ficam protegidos.

## Fala sobre regra de risco

O sistema soma pontos conforme os dados ambientais. Temperatura alta, índice UV elevado, baixa qualidade do ar e grande probabilidade de chuva aumentam a pontuação. Com base nessa pontuação, o risco é classificado como baixo, moderado, alto ou extremo.

## Encerramento

A SkyCare mostra como dados ambientais podem ser usados de forma prática para melhorar a rotina das pessoas. A API pode ser integrada futuramente com aplicativo mobile, painel web e APIs meteorológicas reais.
