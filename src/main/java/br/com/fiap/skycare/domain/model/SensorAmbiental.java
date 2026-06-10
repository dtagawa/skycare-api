package br.com.fiap.skycare.domain.model;

import br.com.fiap.skycare.domain.enums.TipoSensor;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@DiscriminatorValue("AMBIENTAL")
public class SensorAmbiental extends SensorBase {
    private String fonteDados;
    private String descricao;

    public SensorAmbiental(String nome, TipoSensor tipo, String fonteDados, String descricao) {
        super(nome, tipo);
        this.fonteDados = fonteDados;
        this.descricao = descricao;
    }
}
