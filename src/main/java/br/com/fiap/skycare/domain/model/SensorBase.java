package br.com.fiap.skycare.domain.model;

import br.com.fiap.skycare.domain.enums.TipoSensor;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Table;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@EqualsAndHashCode(of = "id")
@Entity
@Table(name = "tb_sensor")
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "categoria")
public abstract class SensorBase {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    @Enumerated(EnumType.STRING)
    private TipoSensor tipo;

    protected SensorBase(String nome, TipoSensor tipo) {
        this.nome = nome;
        this.tipo = tipo;
    }
}
