package org.andtec.beneficios.consumer;

import lombok.RequiredArgsConstructor;
import org.andtec.beneficios.business.BeneficioService;
import org.andtec.beneficios.dtos.BeneficioRequest;
import org.springframework.amqp.rabbit.annotation.RabbitListener;

import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
@RequiredArgsConstructor
public class BeneficioConsumer {

    private final ObjectMapper objectMapper;
    private final BeneficioService beneficioService;

    @RabbitListener(queues = "${beneficios-queue}")
    public void litenQueue(@Payload String message) {
        try {
            BeneficioRequest beneficioMessage = objectMapper.readValue(message, BeneficioRequest.class);
            System.out.println("Benefício recebido: " + beneficioMessage);
            beneficioService.salvarBeneficio(beneficioMessage);
        } catch (Exception e) {
            System.err.println("Erro ao processar a mensagem: " + e.getMessage());
        }

    }
}
