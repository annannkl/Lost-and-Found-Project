package com.example.lostandfound.repository;

import com.example.lostandfound.model.Item;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ItemRepository extends JpaRepository<Item, Long> {

    List<Item> findByCategory_Name(String categoryName);

    List<Item> findByLocationContainingIgnoreCase(String location);

    List<Item> findByStatus(String status);
}