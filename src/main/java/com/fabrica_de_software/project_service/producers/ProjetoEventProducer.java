package com.fabrica_de_software.project_service.producers;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import com.fabrica_de_software.project_service.config.RabbitConfig;
import com.fabrica_de_software.project_service.dtos.NotificacaoDTO;

@Service
public class ProjetoEventProducer {

    private final RabbitTemplate rabbitTemplate;

    public ProjetoEventProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void enviarEventoNotificacao(Long professorId, String tipoEvento) {
        NotificacaoDTO notificacao = new NotificacaoDTO(professorId, tipoEvento);
        
        rabbitTemplate.convertAndSend(RabbitConfig.FILA_EMAIL, notificacao);
        
        System.out.println("Evento disparado para o RabbitMQ: " + tipoEvento + " para o Professor ID: " + professorId);
    }
}