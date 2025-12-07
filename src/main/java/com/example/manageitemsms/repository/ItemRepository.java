package com.example.manageitemsms.repository;

import com.example.manageitemsms.model.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {
    List<Item> findByActive(String active);
    List<Item> findByNameContainingIgnoreCase(String name);
}
