package com.cloud.yagodev.jpa_consultas_qerys.controllers;

import com.cloud.yagodev.jpa_consultas_qerys.domain.dtos.DepartamentoDTO.DepartamentoDTO;
import com.cloud.yagodev.jpa_consultas_qerys.domain.dtos.PessoaDTO.PessoaDTOMinimo;
import com.cloud.yagodev.jpa_consultas_qerys.services.DepartamentoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departamento")
public class DepartamentoController {

    private final DepartamentoService departamentoService;

    public DepartamentoController(DepartamentoService departamentoService) {
        this.departamentoService = departamentoService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<DepartamentoDTO> buscarId(@PathVariable Long id) {
        DepartamentoDTO dto = departamentoService.buscarDepartamentoPorID(id);
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/{id}/pessoas")
    public ResponseEntity<List<PessoaDTOMinimo>> buscarEmpregadosPorDepart(@PathVariable Long id) {
        List<PessoaDTOMinimo> list = departamentoService.listarPorIDDepartamento(id);
        return ResponseEntity.ok(list);
    }

    @GetMapping
    public ResponseEntity<List<DepartamentoDTO>> buscarPorNome(@RequestParam(name = "nome", defaultValue = "") String nome) {
        List<DepartamentoDTO> dto = departamentoService.buscarDepartamentoPorNome(nome);
        return ResponseEntity.ok(dto);
    }
}
