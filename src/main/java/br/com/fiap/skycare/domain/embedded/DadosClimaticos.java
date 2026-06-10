package br.com.fiap.skycare.domain.embedded;

import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class DadosClimaticos {
    @DecimalMin("-30.0")
    @DecimalMax("60.0")
    private Double temperatura;

    @Min(0)
    @Max(500)
    private Integer qualidadeAr;

    @DecimalMin("0.0")
    @DecimalMax("15.0")
    private Double indiceUv;

    @Min(0)
    @Max(100)
    private Integer umidade;

    @Min(0)
    @Max(100)
    private Integer probabilidadeChuva;
}
