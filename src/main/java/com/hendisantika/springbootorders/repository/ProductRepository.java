package com.hendisantika.springbootorders.repository;

import com.hendisantika.springbootorders.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ProductRepository extends JpaRepository<Product, Long> {
}
