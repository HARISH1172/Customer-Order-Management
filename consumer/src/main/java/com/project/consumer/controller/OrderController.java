package com.project.consumer.controller;

import com.project.consumer.entity.Order;
import com.project.consumer.repository.OrderRepository;
import com.project.consumer.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/create/customer/{id}")
    public Order createOrder(@PathVariable Long id, @RequestBody Order order) {
        return orderService.createOrder(id, order);
    }

    @GetMapping("/allorders")
    public List<Order>  findAllOrders(){
        return orderService.getAllOrders();
    }

    @GetMapping("/ordersforcustomer")
    public List<Order> findAllOrdersByCustomerId(Long customerId) {
        return orderService.getAllOrdersByCustomerId(customerId);
    }

    @GetMapping("/orderbyid/{id}")
    public Order findById(@PathVariable Long id) {
        return orderService.findById(id);
    }

    @PutMapping("/update/{id}")
    public Order updateOrder(@PathVariable Long id, @RequestBody Order order) {
        return orderService.updateOrder(id, order);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteOrder(@PathVariable Long id) {
        orderService.deleteOrder(id);
        System.out.println("delete order successfully");
    }


}
