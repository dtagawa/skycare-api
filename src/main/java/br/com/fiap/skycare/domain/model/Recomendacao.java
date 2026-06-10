package br.com.fiap.skycare.domain.model;

import br.com.fiap.skycare.domain.enums.NivelRisco;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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
@Table(name = "tb_recomendacao")
public class Recomendacao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private NivelRisco nivelRisco;

    private String titulo;
    private String mensagem;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "leitura_id")
    private LeituraAmbiental leitura;

    public Recomendacao(NivelRisco nivelRisco, String titulo, String mensagem, LeituraAmbiental leitura) {
        this.nivelRisco = nivelRisco;
        this.titulo = titulo;
        this.mensagem = mensagem;
        this.leitura = leitura;
    }
}
