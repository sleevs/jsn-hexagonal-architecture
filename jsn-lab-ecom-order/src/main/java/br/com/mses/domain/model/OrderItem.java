package br.com.mses.domain.model;

import java.math.BigDecimal;

public record OrderItem (
    String name, 
    BigDecimal value,
    String description
)
{
    
}
