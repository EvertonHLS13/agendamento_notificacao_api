package com.javanauta.agendamento_notificacao_api.infrastructure.entities;

import com.javanauta.agendamento_notificacao_api.infrastructure.enums.StatusModificacaoEnum;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Table(name = "agendamento")
@Entity
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Agendamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String emailDestinatario;
    private String telefoneDestinatario;
    private LocalDateTime dataHoraEnvio;
    private LocalDateTime dataHoraAgendamento;
    private String mensagem;
    private StatusModificacaoEnum statusModificacao;


    @PrePersist
    private void prePersist() {
        this.dataHoraAgendamento = LocalDateTime.now();
        this.statusModificacao = StatusModificacaoEnum.AGENDADO;
    }

}
