package com.productmanagementsystem.productmanagementsystem.Repository;

import com.productmanagementsystem.productmanagementsystem.Model.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ItemRepository extends JpaRepository<Item,Long> {
}
