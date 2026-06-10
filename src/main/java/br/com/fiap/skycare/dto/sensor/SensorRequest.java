package br.com.fiap.skycare.dto.sensor;

import br.com.fiap.skycare.domain.enums.TipoSensor;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record SensorRequest(@NotBlank String nome, @NotNull TipoSensor tipo, @NotBlank String fonteDados, String descricao) {}
