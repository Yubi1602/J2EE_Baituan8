package com.example.Bai7_letranbaokha.repository;

import com.example.Bai7_letranbaokha.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
}