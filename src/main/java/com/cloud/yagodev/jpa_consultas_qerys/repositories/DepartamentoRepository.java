package com.cloud.yagodev.jpa_consultas_qerys.repositories;

import com.cloud.yagodev.jpa_consultas_qerys.domain.entities.Departamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DepartamentoRepository extends JpaRepository<Departamento, Long> {

    List<Departamento> findByNomeIgnoreCase(String nome);
}
