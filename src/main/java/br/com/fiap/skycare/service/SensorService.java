package br.com.fiap.skycare.service;

import br.com.fiap.skycare.domain.model.SensorAmbiental;
import br.com.fiap.skycare.dto.sensor.SensorRequest;
import br.com.fiap.skycare.dto.sensor.SensorResponse;
import br.com.fiap.skycare.exception.ResourceNotFoundException;
import br.com.fiap.skycare.repository.SensorAmbientalRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SensorService {
    private final SensorAmbientalRepository repository;

    public SensorResponse criar(SensorRequest request) {
        var sensor = new SensorAmbiental(request.nome(), request.tipo(), request.fonteDados(), request.descricao());
        return toResponse(repository.save(sensor));
    }

    public List<SensorResponse> listar() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public SensorResponse buscar(Long id) {
        return toResponse(obter(id));
    }

    public SensorResponse atualizar(Long id, SensorRequest request) {
        var sensor = obter(id);
        sensor.setNome(request.nome());
        sensor.setTipo(request.tipo());
        sensor.setFonteDados(request.fonteDados());
        sensor.setDescricao(request.descricao());
        return toResponse(repository.save(sensor));
    }

    public void deletar(Long id) {
        repository.delete(obter(id));
    }

    public SensorAmbiental obter(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Sensor não encontrado"));
    }

    private SensorResponse toResponse(SensorAmbiental sensor) {
        return new SensorResponse(sensor.getId(), sensor.getNome(), sensor.getTipo(), sensor.getFonteDados(), sensor.getDescricao());
    }
}
