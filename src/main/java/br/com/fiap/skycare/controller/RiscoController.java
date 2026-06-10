package br.com.fiap.skycare.controller;

import br.com.fiap.skycare.dto.risco.RiscoResponse;
import br.com.fiap.skycare.service.RiscoService;
import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/riscos")
@RequiredArgsConstructor
public class RiscoController {
    private final RiscoService service;

    @GetMapping("/{leituraId}")
    public ResponseEntity<EntityModel<RiscoResponse>> calcular(@PathVariable Long leituraId) {
        var response = service.calcular(leituraId);
        return ResponseEntity.ok(EntityModel.of(response,
                linkTo(methodOn(RiscoController.class).calcular(leituraId)).withSelfRel(),
                linkTo(methodOn(LeituraController.class).buscar(leituraId)).withRel("leitura")));
    }
}
