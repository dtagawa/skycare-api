package br.com.fiap.skycare.service;

import br.com.fiap.skycare.domain.enums.NivelRisco;
import br.com.fiap.skycare.domain.model.Recomendacao;
import br.com.fiap.skycare.dto.recomendacao.RecomendacaoResponse;
import br.com.fiap.skycare.repository.RecomendacaoRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RecomendacaoService {
    private final RecomendacaoRepository repository;
    private final LeituraService leituraService;
    private final RiscoService riscoService;

    public RecomendacaoResponse gerar(Long leituraId) {
        var leitura = leituraService.obter(leituraId);
        var risco = riscoService.calcular(leituraId);
        var recomendacao = criar(risco.nivel());
        recomendacao.setLeitura(leitura);
        return toResponse(repository.save(recomendacao));
    }

    public List<RecomendacaoResponse> listar() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    private Recomendacao criar(NivelRisco nivel) {
        return switch (nivel) {
            case BAIXO -> new Recomendacao(nivel, "Saída liberada", "Condições boas. Leve água e acompanhe o painel antes de sair.", null);
            case MODERADO -> new Recomendacao(nivel, "Saída com atenção", "Use protetor solar, hidrate-se e evite exposição prolongada.", null);
            case ALTO -> new Recomendacao(nivel, "Risco elevado", "Prefira horários com menos sol e evite esforço físico ao ar livre.", null);
            case EXTREMO -> new Recomendacao(nivel, "Evite sair", "Condição ambiental crítica. Saia apenas se necessário e acompanhe alertas oficiais.", null);
        };
    }

    private RecomendacaoResponse toResponse(Recomendacao r) {
        return new RecomendacaoResponse(r.getId(), r.getLeitura().getId(), r.getNivelRisco(), r.getTitulo(), r.getMensagem());
    }
}
