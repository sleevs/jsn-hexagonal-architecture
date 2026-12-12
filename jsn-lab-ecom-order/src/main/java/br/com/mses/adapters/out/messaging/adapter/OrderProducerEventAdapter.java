package br.com.mses.adapters.out.messaging.adapter;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import br.com.mses.adapters.out.messaging.dto.OrderEventDto;
import br.com.mses.application.ports.out.event.OrderEventProducerPort;



@Component
public class OrderProducerEventAdapter implements OrderEventProducerPort {

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private static final String TOPIC = "ecom-order";

    
    public OrderProducerEventAdapter(KafkaTemplate<String , Object>  kafkaTemplate){
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public void producerOrder(OrderEventDto order) {
        //   Envia para o tópico usando o ID do pedido como chave de partição
        kafkaTemplate.send(TOPIC , order.id().toString() , order);
    }
    
}
