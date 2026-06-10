package br.com.fiap.skycare.config;

import br.com.fiap.skycare.domain.embedded.Coordenadas;
import br.com.fiap.skycare.domain.embedded.DadosClimaticos;
import br.com.fiap.skycare.domain.enums.Role;
import br.com.fiap.skycare.domain.enums.TipoSensor;
import br.com.fiap.skycare.domain.model.Cidade;
import br.com.fiap.skycare.domain.model.LeituraAmbiental;
import br.com.fiap.skycare.domain.model.SensorAmbiental;
import br.com.fiap.skycare.domain.model.Usuario;
import br.com.fiap.skycare.repository.CidadeRepository;
import br.com.fiap.skycare.repository.LeituraAmbientalRepository;
import br.com.fiap.skycare.repository.SensorAmbientalRepository;
import br.com.fiap.skycare.repository.UsuarioRepository;
import java.time.LocalDateTime;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {
    private final UsuarioRepository usuarioRepository;
    private final CidadeRepository cidadeRepository;
    private final SensorAmbientalRepository sensorRepository;
    private final LeituraAmbientalRepository leituraRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (usuarioRepository.count() > 0) {
            return;
        }

        usuarioRepository.save(new Usuario("Davi Tagawa", "davi@skycare.com", passwordEncoder.encode("123456"), Set.of(Role.ROLE_ADMIN, Role.ROLE_USER)));

        var sp = cidadeRepository.save(new Cidade("São Paulo", "SP", new Coordenadas(-23.5505, -46.6333)));
        var rj = cidadeRepository.save(new Cidade("Rio de Janeiro", "RJ", new Coordenadas(-22.9068, -43.1729)));

        var satelite = sensorRepository.save(new SensorAmbiental("Sentinel Ambiental", TipoSensor.SATELITE, "ESA / Dados orbitais simulados", "Leitura ambiental por observação da Terra"));
        var api = sensorRepository.save(new SensorAmbiental("Weather API", TipoSensor.API_METEOROLOGICA, "API meteorológica simulada", "Dados climáticos integrados"));

        leituraRepository.save(new LeituraAmbiental(LocalDateTime.now().minusHours(2), new DadosClimaticos(32.5, 118, 8.7, 59, 35), sp, satelite));
        leituraRepository.save(new LeituraAmbiental(LocalDateTime.now().minusHours(1), new DadosClimaticos(36.2, 166, 11.3, 72, 82), rj, api));
    }
}
