package br.com.fiap.skycare.service;

import br.com.fiap.skycare.domain.enums.NivelRisco;
import br.com.fiap.skycare.domain.model.RiscoClimatico;
import br.com.fiap.skycare.domain.model.RiscoId;
import br.com.fiap.skycare.dto.risco.RiscoResponse;
import br.com.fiap.skycare.repository.RiscoClimaticoRepository;
import java.time.LocalDate;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RiscoService {
    private final RiscoClimaticoRepository repository;
    private final LeituraService leituraService;

    public RiscoResponse calcular(Long leituraId) {
        var leitura = leituraService.obter(leituraId);
        var dados = leitura.getDados();

        var pontos = 0;

        if (dados.getTemperatura() >= 35) pontos += 25;
        else if (dados.getTemperatura() >= 30) pontos += 15;

        if (dados.getQualidadeAr() >= 151) pontos += 30;
        else if (dados.getQualidadeAr() >= 101) pontos += 15;

        if (dados.getIndiceUv() >= 11) pontos += 25;
        else if (dados.getIndiceUv() >= 8) pontos += 15;

        if (dados.getProbabilidadeChuva() >= 80) pontos += 20;
        else if (dados.getProbabilidadeChuva() >= 60) pontos += 10;

        var nivel = classificar(pontos);
        var risco = repository.save(new RiscoClimatico(new RiscoId(leitura.getId(), LocalDate.now()), leitura, nivel, pontos, descricao(nivel)));
        return new RiscoResponse(risco.getId().getLeituraId(), risco.getId().getDataProcessamento(), risco.getNivel(), risco.getPontuacao(), risco.getDescricao());
    }

    private NivelRisco classificar(int pontos) {
        if (pontos >= 75) return NivelRisco.EXTREMO;
        if (pontos >= 50) return NivelRisco.ALTO;
        if (pontos >= 25) return NivelRisco.MODERADO;
        return NivelRisco.BAIXO;
    }

    private String descricao(NivelRisco nivel) {
        return switch (nivel) {
            case BAIXO -> "Condições ambientais estáveis para deslocamento.";
            case MODERADO -> "Atenção a calor, radiação solar ou qualidade do ar.";
            case ALTO -> "Evite exposição prolongada e acompanhe novas atualizações.";
            case EXTREMO -> "Saída não recomendada sem necessidade. Risco ambiental elevado.";
        };
    }
}
