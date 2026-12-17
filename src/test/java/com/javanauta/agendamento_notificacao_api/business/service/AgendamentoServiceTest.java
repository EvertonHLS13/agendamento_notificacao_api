package com.javanauta.agendamento_notificacao_api.business.service;

import com.javanauta.agendamento_notificacao_api.business.mapper.IAgendamentoMapper;
import com.javanauta.agendamento_notificacao_api.controller.dto.in.AgendamentoDTOIn;
import com.javanauta.agendamento_notificacao_api.controller.dto.out.AgendamentoDTOOut;
import com.javanauta.agendamento_notificacao_api.infrastructure.entities.Agendamento;
import com.javanauta.agendamento_notificacao_api.infrastructure.enums.StatusNotificacaoEnum;
import com.javanauta.agendamento_notificacao_api.infrastructure.repository.AgendamentoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AgendamentoServiceTest {

    @InjectMocks
    private AgendamentoService agendamentoService;

    @Mock
    private AgendamentoRepository agendamentoRepository;

    @Mock
    private IAgendamentoMapper agendamentoMapper;

    private AgendamentoDTOIn agendamentoDTOIn;
    private AgendamentoDTOOut agendamentoDTOOut;
    private Agendamento agendamentoEntity;

    @BeforeEach
    void setUp() {
        LocalDateTime dataHoraEnvio = LocalDateTime.of(2099, 1, 1, 10, 30, 0);

        agendamentoEntity = new Agendamento(
                1L,
                "email@gmail.com",
                "55887996578",
                dataHoraEnvio,
                dataHoraEnvio,
                dataHoraEnvio,
                "Favor retornar a loja com urgência",
                StatusNotificacaoEnum.AGENDADO);

        agendamentoDTOIn = new AgendamentoDTOIn(
                "email@gmail.com",
                "55887996578",
                "Favor retornar a loja com urgência",
                dataHoraEnvio);

        agendamentoDTOOut = new AgendamentoDTOOut(
                1L,
                "email@gmail.com",
                "55887996578",
                "Favor retornar a loja com urgência",
                dataHoraEnvio,   // dataHoraEnvio
                dataHoraEnvio,   // dataHoraAgendamento
                dataHoraEnvio,   // dataHoraModificacao
                StatusNotificacaoEnum.AGENDADO);
    }

    @Test
    void deveGravarAgendamentoComSucesso() {
        when(agendamentoMapper.toEntity(agendamentoDTOIn)).thenReturn(agendamentoEntity);
        when(agendamentoRepository.save(agendamentoEntity)).thenReturn(agendamentoEntity);
        when(agendamentoMapper.toDtoOut(agendamentoEntity)).thenReturn(agendamentoDTOOut);

        AgendamentoDTOOut out = agendamentoService.gravarAgendamento(agendamentoDTOIn);

        verify(agendamentoMapper).toEntity(agendamentoDTOIn);
        verify(agendamentoRepository).save(agendamentoEntity);
        verify(agendamentoMapper).toDtoOut(agendamentoEntity);

        assertThat(out).usingRecursiveComparison().isEqualTo(agendamentoDTOOut);
    }
}