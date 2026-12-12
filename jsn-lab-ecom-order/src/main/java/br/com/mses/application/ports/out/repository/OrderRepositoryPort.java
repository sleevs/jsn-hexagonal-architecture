package br.com.mses.application.ports.out.repository;

import java.util.List;

import br.com.mses.domain.model.OrderModel;

public interface OrderRepositoryPort {
    
    public OrderModel create(OrderModel order);
    public List<OrderModel> list();
    public OrderModel findById(Long id);
    public boolean delete(Long id);
    public OrderModel updade(OrderModel order);
}
