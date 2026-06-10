package br.com.fiap.skycare.dto.leitura;

import java.time.LocalDateTime;

public record LeituraResponse(Long id, LocalDateTime dataHora, String cidade, String uf, String sensor, Double temperatura, Integer qualidadeAr, Double indiceUv, Integer umidade, Integer probabilidadeChuva) {}
