package br.com.fiap.skycare.controller;

import br.com.fiap.skycare.dto.recomendacao.RecomendacaoResponse;
import br.com.fiap.skycare.service.RecomendacaoService;
import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/recomendacoes")
@RequiredArgsConstructor
public class RecomendacaoController {
    private final RecomendacaoService service;

    @GetMapping
    public ResponseEntity<CollectionModel<EntityModel<RecomendacaoResponse>>> listar() {
        var lista = service.listar().stream().map(this::toModel).toList();
        return ResponseEntity.ok(CollectionModel.of(lista, linkTo(methodOn(RecomendacaoController.class).listar()).withSelfRel()));
    }

    @GetMapping("/{leituraId}")
    public ResponseEntity<EntityModel<RecomendacaoResponse>> gerar(@PathVariable Long leituraId) {
        return ResponseEntity.ok(toModel(service.gerar(leituraId)));
    }

    private EntityModel<RecomendacaoResponse> toModel(RecomendacaoResponse response) {
        return EntityModel.of(response,
                linkTo(methodOn(RecomendacaoController.class).gerar(response.leituraId())).withSelfRel(),
                linkTo(methodOn(LeituraController.class).buscar(response.leituraId())).withRel("leitura"));
    }
}
