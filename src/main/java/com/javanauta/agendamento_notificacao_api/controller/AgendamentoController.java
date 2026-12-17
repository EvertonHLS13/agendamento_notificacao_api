package com.javanauta.agendamento_notificacao_api.controller;

import com.javanauta.agendamento_notificacao_api.business.service.AgendamentoService;
import com.javanauta.agendamento_notificacao_api.controller.dto.in.AgendamentoDTOIn;
import com.javanauta.agendamento_notificacao_api.controller.dto.out.AgendamentoDTOOut;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/agendamento")
public class AgendamentoController {

    private final AgendamentoService agendamentoService;

    @PostMapping
    public ResponseEntity<AgendamentoDTOOut> gravarAgendamentos(@RequestBody AgendamentoDTOIn agendamento) {
        return ResponseEntity.ok(agendamentoService.gravarAgendamento(agendamento));
    }


    @GetMapping("/{id}")
    public ResponseEntity<AgendamentoDTOOut> buscarAgendamentoPorId(@PathVariable("id") Long id) {
        return ResponseEntity.ok(agendamentoService.buscarAgendamentoPorId(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancelarAgendamento(@PathVariable("id") Long id) {
        agendamentoService.cancelarAgendamento(id);
        return ResponseEntity.noContent().build();
    }
}
