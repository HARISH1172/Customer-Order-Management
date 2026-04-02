package com.project.consumer.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import java.time.LocalDateTime;

@Data
@RequiredArgsConstructor
@Entity
@Table(name = "Orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderId;

    private LocalDateTime orderDate;

    @Column(nullable = false)
    private double orderAmount;

    @Enumerated(EnumType.STRING)
    private Status orderStatus;

    @JsonIgnoreProperties("orders")
    @ManyToOne
    @JoinColumn(name= "customerId", nullable = false)
    private Customer customer;
}
