package br.com.mses.adapters.in.web.mapper;

import br.com.mses.adapters.in.web.dto.OrderRequestDto;
import br.com.mses.adapters.in.web.dto.OrderResponseDto;
import br.com.mses.domain.model.OrderModel;

public class OrderMapper {

    public static OrderModel requestToOrderDomain(OrderRequestDto dto){
        return null;
    }

    public static OrderRequestDto orderDomainoRequest(OrderModel order){
        return null;
    }


        public static OrderModel responseToOrderDomain(OrderResponseDto dto){
        return null;
    }

    public static OrderResponseDto orderDomainToResponse(OrderModel order){

        return new OrderResponseDto(
                    order.getId(),
                    order.getEmail(),
                    order.getAddress(),
                    order.getStatus(),
                    order.getItens(),
                    order.getTotal()
                );
    }
    
    
}
