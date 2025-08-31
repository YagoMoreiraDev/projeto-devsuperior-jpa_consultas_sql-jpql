package com.cloud.yagodev.jpa_consultas_qerys.domain.dtos.PessoaDTO;

import com.cloud.yagodev.jpa_consultas_qerys.domain.entities.Pessoa;

public class PessoaDTOMinimo {
    private Long id;
    private String nome;
    private double salario;

    public PessoaDTOMinimo() {
    }

    public PessoaDTOMinimo(Pessoa pessoa) {
        id = pessoa.getId();
        nome = pessoa.getNome();
        salario = pessoa.getSalario();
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
}
