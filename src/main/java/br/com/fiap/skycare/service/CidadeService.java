package br.com.fiap.skycare.service;

import br.com.fiap.skycare.domain.embedded.Coordenadas;
import br.com.fiap.skycare.domain.model.Cidade;
import br.com.fiap.skycare.dto.cidade.CidadeRequest;
import br.com.fiap.skycare.dto.cidade.CidadeResponse;
import br.com.fiap.skycare.exception.ResourceNotFoundException;
import br.com.fiap.skycare.repository.CidadeRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CidadeService {
    private final CidadeRepository repository;

    public CidadeResponse criar(CidadeRequest request) {
        var cidade = new Cidade(request.nome(), request.uf().toUpperCase(), new Coordenadas(request.latitude(), request.longitude()));
        return toResponse(repository.save(cidade));
    }

    public List<CidadeResponse> listar() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    public CidadeResponse buscar(Long id) {
        return toResponse(obter(id));
    }

    public CidadeResponse atualizar(Long id, CidadeRequest request) {
        var cidade = obter(id);
        cidade.setNome(request.nome());
        cidade.setUf(request.uf().toUpperCase());
        cidade.setCoordenadas(new Coordenadas(request.latitude(), request.longitude()));
        return toResponse(repository.save(cidade));
    }

    public void deletar(Long id) {
        repository.delete(obter(id));
    }

    public Cidade obter(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Cidade não encontrada"));
    }

    private CidadeResponse toResponse(Cidade cidade) {
        return new CidadeResponse(cidade.getId(), cidade.getNome(), cidade.getUf(), cidade.getCoordenadas().getLatitude(), cidade.getCoordenadas().getLongitude());
    }
}
