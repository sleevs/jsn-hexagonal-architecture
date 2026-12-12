package br.com.mses.adapters.in.web.dto;

import java.util.List;

import br.com.mses.domain.model.OrderItem;

public record OrderRequestDto (

    Long Id,
    String email,
    Long userId,
    List<OrderItem> items,
    String address
) { }
