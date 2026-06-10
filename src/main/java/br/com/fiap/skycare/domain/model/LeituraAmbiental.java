package br.com.fiap.skycare.domain.model;

import br.com.fiap.skycare.domain.embedded.DadosClimaticos;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@EqualsAndHashCode(of = "id")
@Entity
@Table(name = "tb_leitura_ambiental")
public class LeituraAmbiental {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime dataHora;

    @Embedded
    private DadosClimaticos dados;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cidade_id", nullable = false)
    private Cidade cidade;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sensor_id", nullable = false)
    private SensorAmbiental sensor;

    public LeituraAmbiental(LocalDateTime dataHora, DadosClimaticos dados, Cidade cidade, SensorAmbiental sensor) {
        this.dataHora = dataHora;
        this.dados = dados;
        this.cidade = cidade;
        this.sensor = sensor;
    }
}
