package com.cloud.yagodev.jpa_consultas_qerys.domain.dtos.DepartamentoDTO;

import com.cloud.yagodev.jpa_consultas_qerys.domain.entities.Departamento;

public class DepartamentoDTO {
    private Long id;
    private String nome;

    public DepartamentoDTO() {
    }

    public DepartamentoDTO(Departamento departamento) {
        this.id = departamento.getId();
        this.nome = departamento.getNome();
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

}
