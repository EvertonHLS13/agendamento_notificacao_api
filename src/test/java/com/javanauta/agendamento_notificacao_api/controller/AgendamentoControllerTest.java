package com.javanauta.agendamento_notificacao_api.controller;

import com.javanauta.agendamento_notificacao_api.business.service.AgendamentoService;
import com.javanauta.agendamento_notificacao_api.controller.dto.in.AgendamentoDTOIn;
import com.javanauta.agendamento_notificacao_api.controller.dto.out.AgendamentoDTOOut;
import com.javanauta.agendamento_notificacao_api.infrastructure.enums.StatusNotificacaoEnum;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDateTime;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
class AgendamentoControllerTest {

    @InjectMocks
    private AgendamentoController agendamentoController;

    @Mock
    private AgendamentoService service;

    private AgendamentoDTOIn agendamentoDTOIn;

    private AgendamentoDTOOut agendamentoDTOOut;

    private MockMvc mockMvc;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(agendamentoController).build();

        LocalDateTime dataHoraEnvio = LocalDateTime.of(2099, 1, 1, 10, 30, 0);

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
    void deveCriarAgendamentoComSucesso() throws Exception {
        when(service.gravarAgendamento(agendamentoDTOIn)).thenReturn(agendamentoDTOOut);

        mockMvc.perform(post("/agendamento")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsBytes(agendamentoDTOIn)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.emailDestinatario").value(agendamentoDTOOut.emailDestinatario()))
                .andExpect(jsonPath("$.telefoneDestinatario").value(agendamentoDTOOut.telefoneDestinatario()))
                .andExpect(jsonPath("$.mensagem").value(agendamentoDTOOut.mensagem()))
                .andExpect(jsonPath("$.dataHoraEnvio").value("01-01-2099 10:30:00"))
                .andExpect(jsonPath("$.statusNotificacao").value("AGENDADO"));

        verify(service).gravarAgendamento(agendamentoDTOIn);
    }
}