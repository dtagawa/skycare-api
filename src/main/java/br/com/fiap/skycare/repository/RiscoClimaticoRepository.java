package br.com.fiap.skycare.repository;

import br.com.fiap.skycare.domain.model.RiscoClimatico;
import br.com.fiap.skycare.domain.model.RiscoId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RiscoClimaticoRepository extends JpaRepository<RiscoClimatico, RiscoId> {

}
