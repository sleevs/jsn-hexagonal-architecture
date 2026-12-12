package br.com.mses.adapters.out.persistence.mapper;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import br.com.mses.adapters.out.persistence.entity.ItemEntity;
import br.com.mses.adapters.out.persistence.entity.OrderEntity;
import br.com.mses.domain.model.OrderItem;
import br.com.mses.domain.model.OrderModel;

public class OrderEntityMapper {
    
    public static OrderModel entityToDomain(OrderEntity entity , List<ItemEntity> itens){
        
        List<OrderItem> listItens = new ArrayList<>();
        for(ItemEntity item : itens ){
            listItens.add(ItemEntityMapper.entityToDomain(item));
        }
   return  OrderModel.create(entity.getOrderId(), entity.getUserId(), entity.getEmail(), entity.getAddress() ,listItens ) ;
   
    }

    public static OrderEntity domaiToEntity(OrderModel order){


    return new OrderEntity(order.getEmail(), order.getStatus(), order.getUserId(), order.getAddress(), order.getTotal(),new Date());
      
       
    }


}
