package com.coherent.kyntra_auth_service.repository;

import com.coherent.kyntra_auth_service.model.Orders;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.Optional;

@Repository
public interface OrdersRepository extends JpaRepository<Orders,Long> {
    Optional<Orders> findByIdAndIsActiveTrue(Long orderId);
}
