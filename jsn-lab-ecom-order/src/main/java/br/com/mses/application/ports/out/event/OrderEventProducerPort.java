package br.com.mses.application.ports.out.event;

import br.com.mses.adapters.out.messaging.dto.OrderEventDto;


public interface OrderEventProducerPort {
    

    public void producerOrder(OrderEventDto order);
}
