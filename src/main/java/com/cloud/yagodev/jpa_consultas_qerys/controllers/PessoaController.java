package com.cloud.yagodev.jpa_consultas_qerys.controllers;

import com.cloud.yagodev.jpa_consultas_qerys.domain.dtos.PessoaDTO.PessoaDTOForma_1;
import com.cloud.yagodev.jpa_consultas_qerys.domain.dtos.PessoaDTO.PessoaDTOForma_2;
import com.cloud.yagodev.jpa_consultas_qerys.domain.dtos.PessoaDTO.PessoaDTOMinimo;
import com.cloud.yagodev.jpa_consultas_qerys.domain.entities.Pessoa;
import com.cloud.yagodev.jpa_consultas_qerys.services.PessoaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/pessoas")
public class PessoaController {

    private final PessoaService pessoaService;

    public PessoaController(PessoaService pessoaService) {
        this.pessoaService = pessoaService;
    }

    @PostMapping
    public ResponseEntity<PessoaDTOForma_1> inserir(@RequestBody PessoaDTOForma_1 pessoaDTOForma1) {
        pessoaDTOForma1 = pessoaService.inserirNovaPessoa(pessoaDTOForma1);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequestUri()
                .path("/{id}")
                .buildAndExpand(pessoaDTOForma1.getId())
                .toUri();

        return ResponseEntity
                .created(uri)
                .body(pessoaDTOForma1);
    }

    @PostMapping("/forma2")
    public ResponseEntity<PessoaDTOForma_2> inserir(@RequestBody PessoaDTOForma_2 pessoaDTOForma2) {
        pessoaDTOForma2 = pessoaService.inserirNovaPessoa(pessoaDTOForma2);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequestUri()
                .path("/{id}")
                .buildAndExpand(pessoaDTOForma2.getId())
                .toUri();

        return ResponseEntity
                .created(uri)
                .body(pessoaDTOForma2);
    }

    @GetMapping
    public ResponseEntity<List<PessoaDTOForma_1>> listarTodos() {
        List<PessoaDTOForma_1> minhaLista = pessoaService.buscarTodos();
        return ResponseEntity.ok(minhaLista);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PessoaDTOForma_1> buscarId(@PathVariable Long id) {
        return ResponseEntity.ok().body(pessoaService.buscarPorId(id));
    }

    @GetMapping("/minimo/{id}")
    public ResponseEntity<PessoaDTOMinimo> buscarIdMinimo(@PathVariable Long id) {
        PessoaDTOMinimo p = pessoaService.buscarPorIdMinimo(id);
        return ResponseEntity.ok().body(p);
    }
}
