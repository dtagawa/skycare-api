package br.com.fiap.skycare.controller;

import br.com.fiap.skycare.dto.leitura.LeituraRequest;
import br.com.fiap.skycare.dto.leitura.LeituraResponse;
import br.com.fiap.skycare.service.LeituraService;
import jakarta.validation.Valid;
import java.net.URI;
import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/leituras")
@RequiredArgsConstructor
public class LeituraController {
    private final LeituraService service;

    @PostMapping
    public ResponseEntity<EntityModel<LeituraResponse>> criar(@RequestBody @Valid LeituraRequest request) {
        var response = service.criar(request);
        return ResponseEntity.created(URI.create("/leituras/" + response.id())).body(toModel(response));
    }

    @GetMapping
    public ResponseEntity<CollectionModel<EntityModel<LeituraResponse>>> listar() {
        var lista = service.listar().stream().map(this::toModel).toList();
        return ResponseEntity.ok(CollectionModel.of(lista, linkTo(methodOn(LeituraController.class).listar()).withSelfRel()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EntityModel<LeituraResponse>> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(toModel(service.buscar(id)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EntityModel<LeituraResponse>> atualizar(@PathVariable Long id, @RequestBody @Valid LeituraRequest request) {
        return ResponseEntity.ok(toModel(service.atualizar(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }

    private EntityModel<LeituraResponse> toModel(LeituraResponse response) {
        return EntityModel.of(response,
                linkTo(methodOn(LeituraController.class).buscar(response.id())).withSelfRel(),
                linkTo(methodOn(RiscoController.class).calcular(response.id())).withRel("calcular-risco"),
                linkTo(methodOn(RecomendacaoController.class).gerar(response.id())).withRel("gerar-recomendacao"));
    }
}
