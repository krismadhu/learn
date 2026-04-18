package com.demo.todolist;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Represents a single to-do item in the application.
 * Uses Lombok annotations to reduce boilerplate code.
 */
@Data
@NoArgsConstructor
public class ToDoItem {
    /**
     * Unique identifier for the to-do item.
     * This will be used for editing and deleting items.
     */
    private Long id;

    /**
     * Description of the task to be completed.
     * This is the main content of the to-do item.
     */
    private String description;

    /**
     * Status of the to-do item.
     * Possible values: "PENDING", "COMPLETED", "IN_PROGRESS"
     */
    private String status; // e.g., "PENDING", "COMPLETED"

    /**
     * Constructor to initialize a to-do item with description.
     * @param description Description of the task
     */
    public ToDoItem(String description) {
        this.description = description;
        this.status = "PENDING";
    }
}