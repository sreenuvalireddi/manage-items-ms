package com.example.manageitemsms.service;

import com.example.manageitemsms.model.Item;
import com.example.manageitemsms.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ItemService {
    @Autowired
    private ItemRepository itemRepository;

    // Get all items
    public List<Item> getAllItems() {
        return itemRepository.findAll();
    }

    // Get item by ID
    public Optional<Item> getItemById(Long id) {
        return itemRepository.findById(id);
    }

    // Create item
    public Item createItem(Item item) {
        return itemRepository.save(item);
    }

    // Update item
    public Item updateItem(Long id, Item itemDetails) {
        return itemRepository.findById(id).map(item -> {
            item.setName(itemDetails.getName());
            item.setDescription(itemDetails.getDescription());
            item.setCategory(itemDetails.getCategory());
            item.setPrice(itemDetails.getPrice());
            item.setQuantity(itemDetails.getQuantity());
            item.setActive(itemDetails.getActive());
            return itemRepository.save(item);
        }).orElseThrow(() -> new RuntimeException("Item not found with id: " + id));
    }

    // Delete item
    public void deleteItem(Long id) {
        itemRepository.deleteById(id);
    }

    // Get active items
    public List<Item> getActiveItems() {
        return itemRepository.findByActive("true");
    }

    // Search items by name
    public List<Item> searchItems(String name) {
        return itemRepository.findByNameContainingIgnoreCase(name);
    }
}
