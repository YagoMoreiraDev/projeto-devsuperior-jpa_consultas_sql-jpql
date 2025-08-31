package com.cloud.yagodev.jpa_consultas_qerys.services;

import com.cloud.yagodev.jpa_consultas_qerys.domain.dtos.DepartamentoDTO.DepartamentoDTO;
import com.cloud.yagodev.jpa_consultas_qerys.domain.dtos.PessoaDTO.PessoaDTOMinimo;
import com.cloud.yagodev.jpa_consultas_qerys.domain.entities.Departamento;
import com.cloud.yagodev.jpa_consultas_qerys.domain.entities.Pessoa;
import com.cloud.yagodev.jpa_consultas_qerys.repositories.DepartamentoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DepartamentoService {
    private final DepartamentoRepository departamentoRepository;

    public DepartamentoService(DepartamentoRepository departamentoRepository) {
        this.departamentoRepository = departamentoRepository;
    }

    @Transactional(readOnly = true)
    public DepartamentoDTO buscarDepartamentoPorID(Long id) {
        Departamento depto = departamentoRepository.findById(id).get();
        return new DepartamentoDTO(depto);
    }

    @Transactional(readOnly = true)
    public List<PessoaDTOMinimo> listarPorIDDepartamento(Long id) {
        Departamento depto = departamentoRepository.findById(id).get();
        List<Pessoa> list = depto.getPessoaList();
        return list.stream().map(item -> new PessoaDTOMinimo(item)).toList();
    }

    @Transactional(readOnly = true)
    public List<DepartamentoDTO> buscarDepartamentoPorNome(String nome) {
        List<Departamento> depto = departamentoRepository.findByNomeIgnoreCase(nome);
        return depto.stream().map(item -> new DepartamentoDTO(item)).toList();
    }
}
