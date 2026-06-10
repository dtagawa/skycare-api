package br.com.fiap.skycare.controller;

import br.com.fiap.skycare.dto.cidade.CidadeRequest;
import br.com.fiap.skycare.dto.cidade.CidadeResponse;
import br.com.fiap.skycare.service.CidadeService;
import jakarta.validation.Valid;
import java.net.URI;
import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/cidades")
@RequiredArgsConstructor
public class CidadeController {
    private final CidadeService service;

    @PostMapping
    public ResponseEntity<EntityModel<CidadeResponse>> criar(@RequestBody @Valid CidadeRequest request) {
        var response = service.criar(request);
        return ResponseEntity.created(URI.create("/cidades/" + response.id())).body(toModel(response));
    }

    @GetMapping
    public ResponseEntity<CollectionModel<EntityModel<CidadeResponse>>> listar() {
        var lista = service.listar().stream().map(this::toModel).toList();
        return ResponseEntity.ok(CollectionModel.of(lista, linkTo(methodOn(CidadeController.class).listar()).withSelfRel()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EntityModel<CidadeResponse>> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(toModel(service.buscar(id)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EntityModel<CidadeResponse>> atualizar(@PathVariable Long id, @RequestBody @Valid CidadeRequest request) {
        return ResponseEntity.ok(toModel(service.atualizar(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }

    private EntityModel<CidadeResponse> toModel(CidadeResponse response) {
        return EntityModel.of(response,
                linkTo(methodOn(CidadeController.class).buscar(response.id())).withSelfRel(),
                linkTo(methodOn(CidadeController.class).listar()).withRel("cidades"));
    }
}
