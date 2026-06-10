package br.com.fiap.skycare.repository;

import br.com.fiap.skycare.domain.model.Cidade;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CidadeRepository extends JpaRepository<Cidade, Long> {

}
