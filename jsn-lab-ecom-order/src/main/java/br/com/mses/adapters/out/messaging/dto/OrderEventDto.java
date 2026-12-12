package br.com.mses.adapters.out.messaging.dto;

import java.math.BigDecimal;

public record OrderEventDto (

     Long id,
     String email,
     BigDecimal total,
     String address,
     String status
){ 
}
