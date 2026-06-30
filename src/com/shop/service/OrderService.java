package com.shop.service;
import com.shop.domain.Order;
import com.shop.persistence.OrderRepository;
import org.springframework.transaction.annotation.Transactional;

public class OrderService {
    private final OrderRepository repo;
    public OrderService(OrderRepository repo) { this.repo = repo; }

    @Transactional
    public Order place(String sku) {
        Order o = new Order(sku);
        repo.save(o);            // Db — correct: persistence is the repository's job, called via the service
        return o;
    }
}
