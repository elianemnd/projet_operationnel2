
package com.example.demo.Services;

import com.example.demo.Entity.OrderDetails;
import com.example.demo.Repository.OrderDetailsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderDetailsService {

    private final OrderDetailsRepository orderDetailsRepository;

    public OrderDetails addOrderDetails(OrderDetails orderDetails) {
        return orderDetailsRepository.save(orderDetails);
    }

    public List<OrderDetails> listOrderDetails() {
        return orderDetailsRepository.findAll();
    }

    public OrderDetails findById(Long id) {
        return orderDetailsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Détail de commande introuvable"));
    }


    public OrderDetails updateOrderDetails(Long id, OrderDetails details) {
        OrderDetails existingDetails = findById(id);

        existingDetails.setPrice(details.getPrice());
        existingDetails.setQuantity(details.getQuantity());
        existingDetails.setOrder(details.getOrder());
        existingDetails.setProduct(details.getProduct());

        return orderDetailsRepository.save(existingDetails);
    }

    public void deleteOrderDetails(Long id) {
        OrderDetails details = findById(id);
        orderDetailsRepository.delete(details);
    }
}

