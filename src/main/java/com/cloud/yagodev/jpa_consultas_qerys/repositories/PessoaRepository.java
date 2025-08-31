package com.cloud.yagodev.jpa_consultas_qerys.repositories;

import com.cloud.yagodev.jpa_consultas_qerys.domain.entities.Pessoa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PessoaRepository extends JpaRepository<Pessoa, Long> {
}
