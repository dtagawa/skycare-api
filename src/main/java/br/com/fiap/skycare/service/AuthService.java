package br.com.fiap.skycare.service;

import br.com.fiap.skycare.domain.enums.Role;
import br.com.fiap.skycare.domain.model.Usuario;
import br.com.fiap.skycare.dto.auth.LoginRequest;
import br.com.fiap.skycare.dto.auth.LoginResponse;
import br.com.fiap.skycare.dto.auth.RegisterRequest;
import br.com.fiap.skycare.repository.UsuarioRepository;
import br.com.fiap.skycare.security.TokenService;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final AuthenticationManager authenticationManager;
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;

    public LoginResponse login(LoginRequest request) {
        var auth = new UsernamePasswordAuthenticationToken(request.email(), request.senha());
        var authentication = authenticationManager.authenticate(auth);
        var usuario = (Usuario) authentication.getPrincipal();
        return new LoginResponse(tokenService.gerarToken(usuario), "Bearer");
    }

    public void registrar(RegisterRequest request) {
        usuarioRepository.findByEmail(request.email()).ifPresent(u -> {
            throw new IllegalArgumentException("E-mail já cadastrado");
        });
        usuarioRepository.save(new Usuario(request.nome(), request.email(), passwordEncoder.encode(request.senha()), Set.of(Role.ROLE_USER)));
    }
}
