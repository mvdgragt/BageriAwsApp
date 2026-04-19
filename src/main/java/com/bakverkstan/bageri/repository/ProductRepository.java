package com.bakverkstan.bageri.repository;

import com.bakverkstan.bageri.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
