package br.com.fiap.skycare.repository;

import br.com.fiap.skycare.domain.model.Recomendacao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RecomendacaoRepository extends JpaRepository<Recomendacao, Long> {

}
