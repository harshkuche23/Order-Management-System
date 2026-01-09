package com.hendisantika.springbootorders.repository;

import com.hendisantika.springbootorders.model.OrderDetails;
import org.springframework.data.jpa.repository.JpaRepository;


public interface OrderDetailsRepository extends JpaRepository<OrderDetails, Long> {
}
