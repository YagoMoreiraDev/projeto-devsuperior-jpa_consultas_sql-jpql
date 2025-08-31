package com.cloud.yagodev.jpa_consultas_qerys.services;

import com.cloud.yagodev.jpa_consultas_qerys.domain.dtos.PessoaDTO.PessoaDTOForma_1;
import com.cloud.yagodev.jpa_consultas_qerys.domain.entities.Departamento;
import com.cloud.yagodev.jpa_consultas_qerys.domain.entities.Pessoa;
import com.cloud.yagodev.jpa_consultas_qerys.repositories.DepartamentoRepository;
import com.cloud.yagodev.jpa_consultas_qerys.repositories.PessoaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PessoaService {

    private final PessoaRepository pessoaRepository;
    private final DepartamentoRepository departamentoRepository;

    public PessoaService(PessoaRepository pessoaRepository,
                         DepartamentoRepository departamentoRepository)
    {
        this.pessoaRepository = pessoaRepository;
        this.departamentoRepository = departamentoRepository;
    }

    @Transactional
    public PessoaDTOForma_1 inserirNovaPessoa(PessoaDTOForma_1 pessoaDTOForma1) {
        Pessoa pessoa = new Pessoa();
        pessoa.setNome(pessoaDTOForma1.getNome());
        pessoa.setSalario(pessoaDTOForma1.getSalario());

        /**/
        //Essa forma traz o nome do departamento
        Departamento departamento = departamentoRepository.getReferenceById(
                pessoaDTOForma1.getDepartamento()
                        .getId()
        );

        /*
        //Essa forma não traz o nome do departamento:
        Departamento departamento = new Departamento();
        departamento.setId(pessoaDTOForma1.getDepartamento().getId());
        */

        pessoa.setDepartamento(departamento);
        pessoa = pessoaRepository.save(pessoa);
        return new PessoaDTOForma_1(pessoa);
    }

    @Transactional(readOnly = true)
    public List<PessoaDTOForma_1> buscarTodos() {
        List<Pessoa> pessoaList = pessoaRepository.findAll();
        return pessoaList.stream().map(item -> new PessoaDTOForma_1(item)).toList();
    }
}
