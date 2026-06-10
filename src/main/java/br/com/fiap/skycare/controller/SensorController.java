package br.com.fiap.skycare.controller;

import br.com.fiap.skycare.dto.sensor.SensorRequest;
import br.com.fiap.skycare.dto.sensor.SensorResponse;
import br.com.fiap.skycare.service.SensorService;
import jakarta.validation.Valid;
import java.net.URI;
import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/sensores")
@RequiredArgsConstructor
public class SensorController {
    private final SensorService service;

    @PostMapping
    public ResponseEntity<EntityModel<SensorResponse>> criar(@RequestBody @Valid SensorRequest request) {
        var response = service.criar(request);
        return ResponseEntity.created(URI.create("/sensores/" + response.id())).body(toModel(response));
    }

    @GetMapping
    public ResponseEntity<CollectionModel<EntityModel<SensorResponse>>> listar() {
        var lista = service.listar().stream().map(this::toModel).toList();
        return ResponseEntity.ok(CollectionModel.of(lista, linkTo(methodOn(SensorController.class).listar()).withSelfRel()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EntityModel<SensorResponse>> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(toModel(service.buscar(id)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EntityModel<SensorResponse>> atualizar(@PathVariable Long id, @RequestBody @Valid SensorRequest request) {
        return ResponseEntity.ok(toModel(service.atualizar(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }

    private EntityModel<SensorResponse> toModel(SensorResponse response) {
        return EntityModel.of(response,
                linkTo(methodOn(SensorController.class).buscar(response.id())).withSelfRel(),
                linkTo(methodOn(SensorController.class).listar()).withRel("sensores"));
    }
}
