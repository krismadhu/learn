package com.demo.todolist;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/todo")
/**
 * REST controller for managing to-do items.
 */
public class ToDoController {
    @Autowired
    private ToDoService toDoService;

    /**
     * Adds a new to-do item.
     * @param item The to-do item data
     * @return ResponseEntity with created item or error
     */
    @PostMapping
    public ResponseEntity<ToDoItem> addItem(@RequestBody ToDoItem item) {
        ToDoItem createdItem = toDoService.addItem(item);
        return new ResponseEntity<>(createdItem, HttpStatus.CREATED);
    }

    /**
     * Retrieves all to-do items.
     * @return List of all items
     */
    @GetMapping
    public ResponseEntity<List<ToDoItem>> getAllItems() {
        List<ToDoItem> items = toDoService.getAllItems();
        return new ResponseEntity<>(items, HttpStatus.OK);
    }

    /**
     * Retrieves a specific to-do item by ID.
     * @param id Item ID
     * @return ResponseEntity with item or 404
     */
    @GetMapping("/{id}")
    public ResponseEntity<ToDoItem> getItemById(@PathVariable Long id) {
        Optional<ToDoItem> item = toDoService.getItemById(id);
        return item.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    /**
     * Updates an existing to-do item.
     * @param id Item ID
     * @param updatedItem Updated data
     * @return ResponseEntity with updated item or error
     */
    @PutMapping("/{id}")
    public ResponseEntity<ToDoItem> updateItem(@PathVariable Long id, @RequestBody ToDoItem updatedItem) {
        Optional<ToDoItem> result = toDoService.updateItem(id, updatedItem);
        return result.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    /**
     * Deletes a to-do item by ID.
     * @param id Item ID
     * @return ResponseEntity with success or error
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable Long id) {
        boolean success = toDoService.deleteItem(id);
        return success ? new ResponseEntity<>(HttpStatus.OK) : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}