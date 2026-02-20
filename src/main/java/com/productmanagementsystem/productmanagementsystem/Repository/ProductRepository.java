package com.productmanagementsystem.productmanagementsystem.Repository;

import com.productmanagementsystem.productmanagementsystem.Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product , Long> {
}
