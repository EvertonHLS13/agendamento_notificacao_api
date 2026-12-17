package com.javanauta.agendamento_notificacao_api.business.service;

import com.javanauta.agendamento_notificacao_api.business.mapper.IAgendamentoMapper;
import com.javanauta.agendamento_notificacao_api.controller.dto.in.AgendamentoDTOIn;
import com.javanauta.agendamento_notificacao_api.controller.dto.out.AgendamentoDTOOut;
import com.javanauta.agendamento_notificacao_api.infrastructure.entities.Agendamento;
import com.javanauta.agendamento_notificacao_api.infrastructure.repository.AgendamentoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AgendamentoService {

     private final AgendamentoRepository repository;
     private final IAgendamentoMapper  agendamentoMapper;

     public AgendamentoDTOOut gravarAgendamento(AgendamentoDTOIn agendamento) {
        return agendamentoMapper.toDtoOut(
          repository.save(agendamentoMapper.toEntity(agendamento)));
     }

     public AgendamentoDTOOut buscarAgendamentoPorId(Long id) {
        return agendamentoMapper.toDtoOut(
          repository.findById(id).orElseThrow(() -> new RuntimeException("Agendamento não encontrado")));
     }

     public void cancelarAgendamento(Long id) {
        Agendamento agendamento = repository.
                findById(id).orElseThrow(() -> new RuntimeException("Agendamento não encontrado"));
        repository.save(agendamentoMapper.toEntityCancelamento(agendamento));
     }

}
