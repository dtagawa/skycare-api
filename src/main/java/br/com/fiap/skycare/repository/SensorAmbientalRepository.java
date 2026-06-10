package br.com.fiap.skycare.repository;

import br.com.fiap.skycare.domain.model.SensorAmbiental;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SensorAmbientalRepository extends JpaRepository<SensorAmbiental, Long> {

}
