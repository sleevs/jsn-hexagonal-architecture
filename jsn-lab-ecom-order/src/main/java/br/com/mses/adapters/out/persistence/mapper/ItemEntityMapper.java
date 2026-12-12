package br.com.mses.adapters.out.persistence.mapper;

import br.com.mses.adapters.out.persistence.entity.ItemEntity;
import br.com.mses.domain.model.OrderItem;

public class ItemEntityMapper {

    public static OrderItem entityToDomain(ItemEntity entity){

        return new OrderItem(entity.getName(), entity.getValue(), entity.getDescription());
    }

    public static ItemEntity domainToEntity(OrderItem item){
        return new ItemEntity(item.name() , item.value() , item.description());
    }



    
}
