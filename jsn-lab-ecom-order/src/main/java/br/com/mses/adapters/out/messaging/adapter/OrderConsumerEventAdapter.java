package br.com.mses.adapters.out.messaging.adapter;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import br.com.mses.adapters.out.messaging.dto.OrderEventDto;
import br.com.mses.application.ports.out.event.OrderEventConsumerPort;
import br.com.mses.domain.model.OrderModel;

@Component
public class OrderConsumerEventAdapter implements OrderEventConsumerPort{

     private final KafkaTemplate<String, Object> kafkaTemplate;
  
    private static final String TOPIC = "ecom-order";

    public OrderConsumerEventAdapter(KafkaTemplate<String, Object> kafkaTemplate){
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public void consumerOrder(OrderModel order) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'consumerOrder'");
    }

    /*
    
    @KafkaListener(
    topics = "payment-events", 
    groupId = "order-service-group",
    // Tells Spring to use our precise config bean for deserialization
    containerFactory = "paymentKafkaListenerContainerFactory"
    )
    @Override
    public void consumerOrder(OrderModel order) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'consumerOrder'");
    }
    */

}