package com.agroflow.central.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String QUEUE_INVENTARIO = "cola_inventario";
    public static final String EXCHANGE_COSECHAS = "cosechas";
    public static final String ROUTING_KEY_NUEVA_COSECHA = "nueva_cosecha";

    @Bean
    public Queue inventarioQueue() {
        return new Queue(QUEUE_INVENTARIO, true);
    }

    // En un escenario real, también se definirían Exchanges y Bindings aquí
    // @Bean
    // public TopicExchange cosechasExchange() {
    //     return new TopicExchange(EXCHANGE_COSECHAS);
    // }
    //
    // @Bean
    // public Binding bindingInventario(Queue inventarioQueue, TopicExchange cosechasExchange) {
    //     return BindingBuilder.bind(inventarioQueue).to(cosechasExchange).with(ROUTING_KEY_NUEVA_COSECHA);
    // }
}
