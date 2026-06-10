package br.com.fiap.skycare.domain.model;

import br.com.fiap.skycare.domain.embedded.Coordenadas;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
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
@Table(name = "tb_cidade")
public class Cidade {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String uf;

    @Embedded
    private Coordenadas coordenadas;

    public Cidade(String nome, String uf, Coordenadas coordenadas) {
        this.nome = nome;
        this.uf = uf;
        this.coordenadas = coordenadas;
    }
}
