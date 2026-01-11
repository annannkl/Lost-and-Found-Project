package com.example.lostandfound.service;

import com.example.lostandfound.dto.ItemRequest;
import com.example.lostandfound.model.Item;

import java.util.List;
import java.util.Optional;

/**
 * Service interface for item-related operations.
 * Handles adding, retrieving, listing, and deleting items.
 */
public interface ItemService {

    /**
     * Adds a new lost or found item.
     * @param item Item entity to add
     * @return Saved item
     */
    Item addItem(Item item);

    /**
     * Retrieves an item by its ID.
     * @param id Item ID
     * @return Optional<Item>
     */
    Optional<Item> getItemById(Long id);

    /**
     * Retrieves all items.
     * @return List of all items
     */
    List<Item> getAllItems();

    /**
     * Retrieves items by category name.
     * @param categoryName Name of the category
     * @return List of items in the category
     */
    List<Item> getItemsByCategory(String categoryName);

    /**
     * Deletes an item by ID.
     * @param id Item ID
     */
    void deleteItem(Long id);

    void createFromRequest(ItemRequest request, String username);
}