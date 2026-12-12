package br.com.mses.adapters.out.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.mses.adapters.out.persistence.entity.ItemEntity;

@Repository
public interface SpringDataItemRepository extends JpaRepository<ItemEntity, Long>{

    /*
    @Query("""
    SELECT o, i
    FROM OrderEntity o
    JOIN ItemEntity i ON i.orderId = o.id
    WHERE o.id = :orderId
    """)
    List<Object[]> findOrderWithItems(@Param("orderId") Long orderId);
    
    */
    
}
