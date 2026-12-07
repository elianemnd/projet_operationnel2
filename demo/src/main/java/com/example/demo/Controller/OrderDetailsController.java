package com.example.demo.Controller;

import com.example.demo.Entity.OrderDetails;
import com.example.demo.Services.OrderDetailsService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.w3c.dom.stylesheets.LinkStyle;

import java.util.List;

@RestController
@RequestMapping("/api/v1/order-details")
@RequiredArgsConstructor
public class OrderDetailsController {
    private final OrderDetailsService orderDetailsService;

    @PostMapping
    public OrderDetails addOrderDetails(
            @RequestBody OrderDetails orderDetails){
            return orderDetailsService.addOrderDetails(orderDetails);
    }
    @GetMapping
    public List<OrderDetails> listOrderDetails(){
        return orderDetailsService.listOrderDetails();
    }
    @GetMapping("/{id}")
    public OrderDetails findById(@PathVariable Long id) {
        return orderDetailsService.findById(id);
    }
    @PutMapping("/{id}")
    public OrderDetails updateOrderDetails(
            @PathVariable Long id,
            @RequestBody OrderDetails details) {
        return orderDetailsService.updateOrderDetails(id, details);
    }
    @DeleteMapping("/{id}")
    public void deleteOrderDetails(@PathVariable Long id) {
        orderDetailsService.deleteOrderDetails(id);
    }
}
