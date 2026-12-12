package br.com.mses.adapters.in.web.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.mses.adapters.in.web.dto.OrderRequestDto;
import br.com.mses.adapters.in.web.dto.OrderResponseDto;
import br.com.mses.application.usecase.CreateOrderService;
import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/ecom/order")
public class OrderController {
  
    private CreateOrderService createOrderService;

    public OrderController(CreateOrderService createOrderService){
        this.createOrderService = createOrderService;
    }

    @PostMapping("/v1/create")
    @Operation(summary = "Create a new order and send to Kafka")
    public ResponseEntity<OrderResponseDto> create (@RequestBody OrderRequestDto request){

        OrderResponseDto responseDto = createOrderService.createOrder(request);
        return ResponseEntity.ok(responseDto);
    }

    /*
    
    @GetMapping("/{id}")
    @Operation(summary = "Consulta pedido por ID")
    public ResponseEntity<OrderEvent> getOrder(@PathVariable String id) {
        // simula consulta JPA
        return ResponseEntity.ok(new OrderEvent(id, "Item Teste", 1));
    }
    */
}
