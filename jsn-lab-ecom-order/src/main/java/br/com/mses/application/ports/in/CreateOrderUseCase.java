package br.com.mses.application.ports.in;

import br.com.mses.adapters.in.web.dto.OrderRequestDto;
import br.com.mses.adapters.in.web.dto.OrderResponseDto;


public interface CreateOrderUseCase {
    
    public OrderResponseDto createOrder(OrderRequestDto order);
}
