package com.javanauta.agendamento_notificacao_api.infrastructure.repository;

import com.javanauta.agendamento_notificacao_api.infrastructure.entities.Agendamento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {
    List<Agendamento> id(Long id);
}
