package br.com.mses.application.ports.out.repository;

import java.util.List;

import br.com.mses.domain.model.OrderItem;

public interface ItemRepositoryPort {
    
    public OrderItem create(OrderItem item);
    public List<OrderItem> list();
    public OrderItem findById(Long id);
    public boolean delete(Long id);
    public OrderItem updade(OrderItem item);
}
