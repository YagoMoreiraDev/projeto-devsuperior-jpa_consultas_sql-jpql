package com.cloud.yagodev.jpa_consultas_qerys.domain.dtos.PessoaDTO;

import com.cloud.yagodev.jpa_consultas_qerys.domain.dtos.DepartamentoDTO.DepartamentoDTO;
import com.cloud.yagodev.jpa_consultas_qerys.domain.entities.Pessoa;

public class PessoaDTOForma_2 {

    private Long id;
    private String nome;
    private double salario;
    private Long departamentoId;

    public PessoaDTOForma_2() {
    }

    public PessoaDTOForma_2(Pessoa entidade) {
        id = entidade.getId();
        nome = entidade.getNome();
        salario = entidade.getSalario();
        departamentoId = getDepartamentoId();
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public double getSalario() {
        return salario;
    }

    public Long getDepartamentoId() {
        return departamentoId;
    }
}
