package br.com.fiap.skycare.domain.model;

import br.com.fiap.skycare.domain.enums.NivelRisco;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "tb_risco_climatico")
public class RiscoClimatico {
    @EmbeddedId
    private RiscoId id;

    @OneToOne
    @MapsId("leituraId")
    @JoinColumn(name = "leitura_id")
    private LeituraAmbiental leitura;

    @Enumerated(EnumType.STRING)
    private NivelRisco nivel;

    private Integer pontuacao;
    private String descricao;

    public RiscoClimatico(RiscoId id, LeituraAmbiental leitura, NivelRisco nivel, Integer pontuacao, String descricao) {
        this.id = id;
        this.leitura = leitura;
        this.nivel = nivel;
        this.pontuacao = pontuacao;
        this.descricao = descricao;
    }
}
