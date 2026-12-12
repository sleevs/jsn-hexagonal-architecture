package br.com.mses.adapters.out.persistence.adapter;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.mses.adapters.out.persistence.entity.ItemEntity;
import br.com.mses.adapters.out.persistence.entity.OrderEntity;
import br.com.mses.adapters.out.persistence.mapper.ItemEntityMapper;
import br.com.mses.adapters.out.persistence.mapper.OrderEntityMapper;
import br.com.mses.adapters.out.persistence.repository.SpringDataItemRepository;
import br.com.mses.adapters.out.persistence.repository.SpringDataOrderRepository;
import br.com.mses.application.ports.out.repository.OrderRepositoryPort;
import br.com.mses.domain.model.OrderItem;
import br.com.mses.domain.model.OrderModel;


public class OrderRepositoryAdapter implements OrderRepositoryPort{
    
    private SpringDataOrderRepository springDataOrderRepository;
    private SpringDataItemRepository springDataItemRepository;

    public OrderRepositoryAdapter(SpringDataOrderRepository springDataOrderRepository , SpringDataItemRepository springDataItemRepository){
        this.springDataOrderRepository = springDataOrderRepository;
        this.springDataItemRepository = springDataItemRepository;
    }

    @Transactional
    @Override
    public OrderModel create(OrderModel order) {

      OrderEntity entity = springDataOrderRepository.save(OrderEntityMapper.domaiToEntity(order));

      List<ItemEntity> itensEntities = new ArrayList<>();
      for(OrderItem item: order.getItens()){
            itensEntities.add(ItemEntityMapper.domainToEntity(item));
      }


     List<ItemEntity> itemListResult= springDataItemRepository.saveAll(itensEntities);
      
      return OrderEntityMapper.entityToDomain(entity , itemListResult);
    }

    @Override
    public List<OrderModel> list() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'list'");
    }

    @Override
    public OrderModel findById(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findById'");
    }

    @Override
    public boolean delete(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'delete'");
    }

    @Override
    public OrderModel updade(OrderModel order) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updade'");
    }
}
