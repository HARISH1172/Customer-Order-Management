package com.project.consumer.service;

import com.project.consumer.entity.Customer;
import com.project.consumer.entity.Order;
import com.project.consumer.repository.CustomerRepository;
import com.project.consumer.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Service
@RequiredArgsConstructor
public class OrderService {

    private final CustomerRepository customerRepository;
    private final OrderRepository orderRepository;

    public Order createOrder(Long id, Order order) {
        Customer customer = customerRepository.findById(id).orElseThrow(() -> new RuntimeException("Customer with id " + id + " not found"));
        order.setCustomer(customer);    //Link order to the customer
        order.setOrderDate(LocalDateTime.now());
        return orderRepository.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public List<Order> getAllOrdersByCustomerId(Long id) {
        return orderRepository.findByCustomer_CustomerId(id).orElseThrow(() -> new RuntimeException("Customer with id " + id + " not found"));
    }

    public Order findById(Long id) {
        return orderRepository.findById(id).orElseThrow(()-> new RuntimeException("Order Not Found"));
    }

    public Order updateOrder(Long id, Order order) {
        Order currentOrder = orderRepository.findById(id).orElseThrow(()-> new RuntimeException("Order Not Found"));
        currentOrder.setOrderAmount(order.getOrderAmount());
        currentOrder.setOrderStatus(order.getOrderStatus());
        return orderRepository.save(currentOrder);
    }

    public void deleteOrder(Long id) {
        if(!orderRepository.existsById(id)) {
            throw new RuntimeException("Order Not Found");
        }
        orderRepository.deleteById(id);
        System.out.println("Deleted Order with id " + id);
    }
}
