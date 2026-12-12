package br.com.mses.adapters.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import br.com.mses.adapters.out.persistence.adapter.ItemRepositoryAdapter;
import br.com.mses.adapters.out.persistence.adapter.OrderRepositoryAdapter;
import br.com.mses.adapters.out.persistence.repository.SpringDataItemRepository;
import br.com.mses.adapters.out.persistence.repository.SpringDataOrderRepository;
import br.com.mses.application.ports.out.event.OrderEventProducerPort;
import br.com.mses.application.ports.out.repository.ItemRepositoryPort;
import br.com.mses.application.ports.out.repository.OrderRepositoryPort;
import br.com.mses.application.usecase.CreateOrderService;


@Configuration
public class BeanConfig {
    

    
    @Bean
    public OrderRepositoryPort orderRepository(SpringDataOrderRepository springDataOrderRepository , SpringDataItemRepository springDataItemRepository){
        return new OrderRepositoryAdapter(springDataOrderRepository , springDataItemRepository);

    }

      
    @Bean
    public ItemRepositoryPort itemRepository(SpringDataItemRepository springDataItemRepository){
        return new ItemRepositoryAdapter(springDataItemRepository);
    }



    @Bean
    public CreateOrderService createOrderService(OrderRepositoryPort orderRepository ,OrderEventProducerPort orderEventProducerPort){
        return new CreateOrderService(orderRepository , orderEventProducerPort);
    }

}
