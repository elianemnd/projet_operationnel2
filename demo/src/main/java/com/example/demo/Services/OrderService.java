package com.example.demo.Services;

import com.example.demo.Entity.Order;
import com.example.demo.Repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;

    public Order addOrder(Order order){
        return orderRepository.save(order);
    }
    public List<Order> listOrders(){
        return orderRepository.findAll();
    }
    public Order findById(Long id){
        return orderRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Commande introuvable"));
    }
    public Order updateOrder(Long id, Order order) {
        Order existingOrder = findById(id);
        existingOrder.setDateOrder(order.getDateOrder());
        existingOrder.setClient(order.getClient());
        return orderRepository.save(existingOrder);
    }
    public void deleteOrder(Long id) {
        Order existingOrder = findById(id);
        orderRepository.delete(existingOrder);
    }

}

