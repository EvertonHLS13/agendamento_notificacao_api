package com.javanauta.agendamento_notificacao_api.controller;

import com.javanauta.agendamento_notificacao_api.business.service.AgendamentoService;
import com.javanauta.agendamento_notificacao_api.controller.dto.in.AgendamentoDTOIn;
import com.javanauta.agendamento_notificacao_api.controller.dto.out.AgendamentoDTOOut;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/agendamento")
public class AgendamentoController {

    private final AgendamentoService agendamentoService;

    @PostMapping
    public ResponseEntity<AgendamentoDTOOut> gravarAgendamentos(@RequestBody AgendamentoDTOIn agendamento) {
        return ResponseEntity.ok(agendamentoService.gravarAgendamento(agendamento));
    }

}
