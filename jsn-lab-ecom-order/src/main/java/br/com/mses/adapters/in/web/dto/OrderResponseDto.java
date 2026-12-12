package br.com.mses.adapters.in.web.dto;

import java.math.BigDecimal;
import java.util.List;

import br.com.mses.domain.model.OrderItem;

public record OrderResponseDto(

     Long Id,
     String email,
     String address,
     String status,
     List<OrderItem> itens,
     BigDecimal total 
    )


     {}
