package br.com.fiap.skycare.dto.recomendacao;

import br.com.fiap.skycare.domain.enums.NivelRisco;

public record RecomendacaoResponse(Long id, Long leituraId, NivelRisco nivelRisco, String titulo, String mensagem) {}
