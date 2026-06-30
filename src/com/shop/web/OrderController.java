package com.shop.web;
import com.shop.service.OrderService;
import com.shop.domain.Order;
import org.springframework.web.bind.annotation.GetMapping;

public class OrderController {
    private final OrderService service;
    public OrderController(OrderService service) { this.service = service; }

    @GetMapping("/checkout")
    public Order checkout(String sku) { return service.place(sku); }   // -> service, never the repo directly
}
