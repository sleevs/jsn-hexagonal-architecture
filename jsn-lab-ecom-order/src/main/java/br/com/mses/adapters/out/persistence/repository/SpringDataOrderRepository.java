package br.com.mses.adapters.out.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.mses.adapters.out.persistence.entity.OrderEntity;


@Repository
public interface SpringDataOrderRepository extends JpaRepository<OrderEntity,Long>{
    
}
