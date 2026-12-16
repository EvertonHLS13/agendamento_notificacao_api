package com.javanauta.agendamento_notificacao_api.business.mapper;

import com.javanauta.agendamento_notificacao_api.controller.dto.in.AgendamentoDTOIn;
import com.javanauta.agendamento_notificacao_api.controller.dto.out.AgendamentoDTOOut;
import com.javanauta.agendamento_notificacao_api.infrastructure.entities.Agendamento;
import org.mapstruct.Mapper;

import static org.mapstruct.MappingConstants.ComponentModel.SPRING;

@Mapper(componentModel = SPRING)
public interface IAgendamentoMapper {

    Agendamento toEntity(AgendamentoDTOIn agendamento);

    AgendamentoDTOOut toDtoOut(Agendamento agendamento);

}
