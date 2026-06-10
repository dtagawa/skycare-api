package br.com.fiap.skycare.dto.sensor;

import br.com.fiap.skycare.domain.enums.TipoSensor;

public record SensorResponse(Long id, String nome, TipoSensor tipo, String fonteDados, String descricao) {}
