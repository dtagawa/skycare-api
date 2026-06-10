package br.com.fiap.skycare.dto.risco;

import br.com.fiap.skycare.domain.enums.NivelRisco;
import java.time.LocalDate;

public record RiscoResponse(Long leituraId, LocalDate dataProcessamento, NivelRisco nivel, Integer pontuacao, String descricao) {}
