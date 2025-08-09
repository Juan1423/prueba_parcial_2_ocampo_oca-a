package com.agroflow.central.service;

import com.agroflow.central.config.RabbitMQConfig;
import com.agroflow.central.model.Cosecha;
import com.agroflow.central.repository.CosechaRepository;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

@Service
public class CosechaService {

    @Autowired
    private CosechaRepository cosechaRepository;

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @Autowired
    private ObjectMapper objectMapper; // Para construir JSON

    public CosechaService(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    public Cosecha saveCosecha(UUID agricultorId, String producto, Double toneladas) {
        Cosecha cosecha = new Cosecha(agricultorId, producto, toneladas);
        return cosechaRepository.save(cosecha);
    }

    public Cosecha updateCosechaStatus(UUID cosechaId, String newStatus) {
        return cosechaRepository.findById(cosechaId).map(cosecha -> {
            cosecha.updateEstado(newStatus);
            return cosechaRepository.save(cosecha);
        }).orElseThrow(() -> new RuntimeException("Cosecha no encontrada con ID: " + cosechaId));
    }

    public void publishNewCosechaEvent(Cosecha cosecha) {
        try {
            ObjectNode eventMessage = objectMapper.createObjectNode();
            eventMessage.put("evento", "nueva_cosecha");
            eventMessage.put("cosecha_id", cosecha.getId().toString());
            eventMessage.put("producto", cosecha.getProducto());
            eventMessage.put("toneladas", cosecha.getToneladas());
            eventMessage.put("timestamp", LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));

            rabbitTemplate.convertAndSend(
                    RabbitMQConfig.EXCHANGE_COSECHAS,
                    RabbitMQConfig.ROUTING_KEY_NUEVA_COSECHA,
                    eventMessage.toString()
            );
            System.out.println("Evento de nueva cosecha publicado: " + eventMessage.toString());
        } catch (Exception e) {
            System.err.println("Error al publicar evento de nueva cosecha: " + e.getMessage());
        }
    }
}