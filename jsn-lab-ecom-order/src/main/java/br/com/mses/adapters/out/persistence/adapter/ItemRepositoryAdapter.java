package br.com.mses.adapters.out.persistence.adapter;

import java.util.List;
import org.springframework.stereotype.Component;
import br.com.mses.adapters.out.persistence.entity.ItemEntity;
import br.com.mses.adapters.out.persistence.mapper.ItemEntityMapper;
import br.com.mses.adapters.out.persistence.repository.SpringDataItemRepository;
import br.com.mses.application.ports.out.repository.ItemRepositoryPort;
import br.com.mses.domain.model.OrderItem;

public class ItemRepositoryAdapter implements ItemRepositoryPort{


    private SpringDataItemRepository springDataItemRepository;


    public ItemRepositoryAdapter(SpringDataItemRepository springDataItemRepository){
        this.springDataItemRepository = springDataItemRepository;
    }


    @Override
    public OrderItem create(OrderItem item) {

      ItemEntity itemEntity=  ItemEntityMapper.domainToEntity(item);
       ItemEntity newItem = springDataItemRepository.save(itemEntity);
       return ItemEntityMapper.entityToDomain(newItem);
    }


    @Override
    public List<OrderItem> list() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'list'");
    }


    @Override
    public OrderItem findById(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findById'");
    }


    @Override
    public boolean delete(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'delete'");
    }


    @Override
    public OrderItem updade(OrderItem item) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updade'");
    }


  
   
    
}
