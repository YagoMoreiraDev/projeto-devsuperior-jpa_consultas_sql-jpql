package com.cloud.yagodev.jpa_consultas_qerys.domain.dtos.PessoaDTO;

import com.cloud.yagodev.jpa_consultas_qerys.domain.dtos.DepartamentoDTO.DepartamentoDTO;
import com.cloud.yagodev.jpa_consultas_qerys.domain.entities.Pessoa;
import jakarta.persistence.*;

public class PessoaDTOForma_1 {
    private Long id;
    private String nome;
    private double salario;
    private DepartamentoDTO departamento;

    public PessoaDTOForma_1() {
    }

    public PessoaDTOForma_1(Pessoa pessoa) {
        id = pessoa.getId();
        nome = pessoa.getNome();
        salario = pessoa.getSalario();
        departamento = new DepartamentoDTO(pessoa.getDepartamento());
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

    public DepartamentoDTO getDepartamento() {
        return departamento;
    }
}
