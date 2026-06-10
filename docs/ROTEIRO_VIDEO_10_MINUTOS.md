# Roteiro do vídeo de apresentação

Duração máxima: 10 minutos.

## 1. Abertura

Olá, professor. Nosso projeto é a SkyCare API, uma solução desenvolvida em Java com Spring Boot para a Global Solution 2026/1.

## 2. Problema

A previsão do tempo tradicional mostra dados separados. A pessoa vê temperatura ou chuva, mas nem sempre entende o risco real de sair na rua considerando calor, índice UV, qualidade do ar e chuva ao mesmo tempo.

## 3. Solução

A SkyCare recebe dados ambientais, calcula o risco climático e gera uma recomendação de cuidado. O risco pode ser baixo, moderado, alto ou extremo.

## 4. Relação com o tema

A solução se conecta à economia espacial porque utiliza o conceito de observação da Terra, com dados de satélites ambientais e APIs meteorológicas.

## 5. Arquitetura

Mostrar as pastas:
- controller
- service
- repository
- domain
- dto
- security
- config
- exception

## 6. Modelagem

Mostrar:
- Cidade
- SensorBase
- SensorAmbiental
- LeituraAmbiental
- RiscoClimatico
- Recomendacao

Explicar herança, Embedded e chave composta.

## 7. Segurança

Mostrar AuthController, TokenService, SecurityConfig e SecurityFilter.

## 8. Demonstração

No Swagger:
1. Login
2. Authorize com Bearer Token
3. GET /cidades
4. GET /sensores
5. POST /leituras
6. GET /riscos/{id}
7. GET /recomendacoes/{id}

## 9. Validação

Enviar uma leitura inválida para mostrar erro padronizado.

## 10. Encerramento

Falar que a aplicação pode evoluir com dados reais, aplicativo mobile, dashboard e alertas.
