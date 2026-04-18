package com.demo.todolist;

import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Service layer for managing to-do items.
 * Handles business logic and uses a Java List for in-memory storage.
 * Implements logging for all operations.
 */
@Service
@Log4j2
public class ToDoService {
    // In-memory storage for to-do items (will be replaced with Postgres later)
    private List<ToDoItem> items = new ArrayList<>();
    private Long nextId = 1L;

    /**
     * Adds a new to-do item to the list.
     * @param item The to-do item to add
     * @return The added to-do item with generated ID
     */
    public ToDoItem addItem(ToDoItem item) {
        log.info("Adding new to-do item: {}", item.getDescription());
        item.setId(nextId++);
        items.add(item);
        log.debug("Item added with ID: {}", item.getId());
        return item;
    }

    /**
     * Retrieves all to-do items.
     * @return List of all to-do items
     */
    public List<ToDoItem> getAllItems() {
        log.debug("Retrieving all to-do items");
        return new ArrayList<>(items);
    }

    /**
     * Retrieves a specific to-do item by ID.
     * @param id The ID of the item to retrieve
     * @return Optional containing the item if found, empty otherwise
     */
    public Optional<ToDoItem> getItemById(Long id) {
        log.debug("Searching for item with ID: {}", id);
        return items.stream()
                .filter(item -> item.getId().equals(id))
                .findFirst();
    }

    /**
     * Updates an existing to-do item.
     * @param id The ID of the item to update
     * @param updatedItem The updated item data
     * @return The updated item if found, empty otherwise
     */
    public Optional<ToDoItem> updateItem(Long id, ToDoItem updatedItem) {
        log.info("Updating item with ID: {}", id);
        Optional<ToDoItem> existingItem = getItemById(id);

        if (existingItem.isPresent()) {
            ToDoItem item = existingItem.get();
            item.setDescription(updatedItem.getDescription());
            item.setStatus(updatedItem.getStatus());
            log.debug("Item with ID {} updated successfully", id);
            return Optional.of(item);
        } else {
            log.warn("Item with ID {} not found for update", id);
            return Optional.empty();
        }
    }

    /**
     * Deletes a to-do item by ID.
     * @param id The ID of the item to delete
     * @return True if item was deleted, false if not found
     */
    public boolean deleteItem(Long id) {
        log.info("Deleting item with ID: {}", id);
        return items.removeIf(item -> item.getId().equals(id));
    }
}