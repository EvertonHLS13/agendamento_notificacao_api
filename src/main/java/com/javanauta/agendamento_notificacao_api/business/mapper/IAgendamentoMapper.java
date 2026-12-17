package com.javanauta.agendamento_notificacao_api.business.mapper;

import com.javanauta.agendamento_notificacao_api.controller.dto.in.AgendamentoDTOIn;
import com.javanauta.agendamento_notificacao_api.controller.dto.out.AgendamentoDTOOut;
import com.javanauta.agendamento_notificacao_api.infrastructure.entities.Agendamento;
import com.javanauta.agendamento_notificacao_api.infrastructure.enums.StatusNotificacaoEnum;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.time.LocalDateTime;

import static org.mapstruct.MappingConstants.ComponentModel.SPRING;

@Mapper(componentModel = SPRING, imports = {LocalDateTime.class, StatusNotificacaoEnum.class})
public interface IAgendamentoMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "dataHoraAgendamento", ignore = true)
    @Mapping(target = "dataHoraModificacao", ignore = true)
    @Mapping(target = "statusNotificacao", ignore = true)
    Agendamento toEntity(AgendamentoDTOIn agendamento);

    AgendamentoDTOOut toDtoOut(Agendamento agendamento);

    @Mapping(target = "dataHoraModificacao", expression = "java(LocalDateTime.now())")
    @Mapping(target = "statusNotificacao", expression = "java(StatusNotificacaoEnum.CANCELADO)")
    Agendamento toEntityCancelamento(Agendamento agendamento);
}