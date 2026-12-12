package br.com.mses.application.ports.out.event;


import br.com.mses.domain.model.OrderModel;

public interface OrderEventConsumerPort {

    public void consumerOrder(OrderModel order);
    
}
