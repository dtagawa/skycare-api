package br.com.fiap.skycare.service;

import br.com.fiap.skycare.domain.embedded.DadosClimaticos;
import br.com.fiap.skycare.domain.model.LeituraAmbiental;
import br.com.fiap.skycare.dto.leitura.LeituraRequest;
import br.com.fiap.skycare.dto.leitura.LeituraResponse;
import br.com.fiap.skycare.exception.ResourceNotFoundException;
import br.com.fiap.skycare.repository.LeituraAmbientalRepository;
import java.time.LocalDateTime;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LeituraService {
    private final LeituraAmbientalRepository repository;
    private final CidadeService cidadeService;
    private final SensorService sensorService;

    public LeituraResponse criar(LeituraRequest request) {
        var leitura = new LeituraAmbiental(LocalDateTime.now(), dados(request), cidadeService.obter(request.cidadeId()), sensorService.obter(request.sensorId()));
        return toResponse(repository.save(leitura));
    }

    public List<LeituraResponse> listar() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public LeituraResponse buscar(Long id) {
        return toResponse(obter(id));
    }

    public LeituraResponse atualizar(Long id, LeituraRequest request) {
        var leitura = obter(id);
        leitura.setCidade(cidadeService.obter(request.cidadeId()));
        leitura.setSensor(sensorService.obter(request.sensorId()));
        leitura.setDados(dados(request));
        return toResponse(repository.save(leitura));
    }

    public void deletar(Long id) {
        repository.delete(obter(id));
    }

    public LeituraAmbiental obter(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Leitura não encontrada"));
    }

    private DadosClimaticos dados(LeituraRequest request) {
        return new DadosClimaticos(request.temperatura(), request.qualidadeAr(), request.indiceUv(), request.umidade(), request.probabilidadeChuva());
    }

    private LeituraResponse toResponse(LeituraAmbiental leitura) {
        return new LeituraResponse(leitura.getId(), leitura.getDataHora(), leitura.getCidade().getNome(), leitura.getCidade().getUf(),
                leitura.getSensor().getNome(), leitura.getDados().getTemperatura(), leitura.getDados().getQualidadeAr(),
                leitura.getDados().getIndiceUv(), leitura.getDados().getUmidade(), leitura.getDados().getProbabilidadeChuva());
    }
}
