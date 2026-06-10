package br.com.fiap.skycare.dto.leitura;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record LeituraRequest(
        @NotNull Long cidadeId,
        @NotNull Long sensorId,
        @DecimalMin("-30.0") @DecimalMax("60.0") Double temperatura,
        @Min(0) @Max(500) Integer qualidadeAr,
        @DecimalMin("0.0") @DecimalMax("15.0") Double indiceUv,
        @Min(0) @Max(100) Integer umidade,
        @Min(0) @Max(100) Integer probabilidadeChuva
) {}
