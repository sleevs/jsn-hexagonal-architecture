package br.com.mses.application.usecase;

import br.com.mses.adapters.in.web.dto.OrderRequestDto;
import br.com.mses.adapters.in.web.dto.OrderResponseDto;
import br.com.mses.adapters.in.web.mapper.OrderMapper;
import br.com.mses.adapters.out.messaging.dto.OrderEventDto;
import br.com.mses.application.ports.in.CreateOrderUseCase;
import br.com.mses.application.ports.out.event.OrderEventProducerPort;
import br.com.mses.application.ports.out.repository.OrderRepositoryPort;
import br.com.mses.domain.model.OrderModel;

public class CreateOrderService implements CreateOrderUseCase {
    

    private OrderRepositoryPort orderRepository;
    private OrderEventProducerPort orderEventProducerPort;
    
    public CreateOrderService(OrderRepositoryPort orderRepository , OrderEventProducerPort orderEventProducerPort){
        this.orderRepository = orderRepository;
        this.orderEventProducerPort = orderEventProducerPort;
    }

    @Override
    public OrderResponseDto createOrder(OrderRequestDto order) {


          // Executa a regra de negócio e cria o domínio
        OrderModel orderModel = OrderModel.create(order.Id(), order.userId(), order.email() ,order.address(), order.items());
        
          // Salva no banco de dados através da porta do repositório
        OrderModel newOrderModel = orderRepository.create(orderModel);

          // O APPLICATION chama a operação de mensageria usando a porta
        OrderEventDto event = new OrderEventDto(newOrderModel.getId(), newOrderModel.getEmail() , newOrderModel.getTotal(), newOrderModel.getAddress(), newOrderModel.getStatus());
        orderEventProducerPort.producerOrder(event);

      return OrderMapper.orderDomainToResponse(newOrderModel);
   }
    

    
}
