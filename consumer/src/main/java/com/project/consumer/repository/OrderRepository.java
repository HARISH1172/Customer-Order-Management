package com.project.consumer.repository;

import com.project.consumer.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrderRepository  extends JpaRepository<Order, Long> {

    Optional<List<Order>> findByCustomer_CustomerId(Long customerId);
}
