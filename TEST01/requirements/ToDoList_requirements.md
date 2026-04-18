# To-Do List Application Requirements

## Overview
A simple to-do list application built with Java Spring Boot, designed to manage tasks with **add**, **edit**, and **remove** functionalities. Built using JDK 21, **Lombok** for reduced boilerplate code, and **Logger** (filtered or intercepted) for logging. Currently uses an in-memory Java List for data storage, with plans to migrate to Postgres in the future.

## Features
- **Add Item**: Users can add new to-do items via a REST API.
- **Edit Item**: Update existing items through a PUT request.
- **Remove Item**: Delete items by ID via a DELETE request.
- **Logging**: Implementation of filtered or intercepted logging to track operations.
- **Build Tool**: Utilizes Groovy for build automation via Gradle.
- **Server**: Deploys on Tomcat (embedded initially, with external Tomcat for later deployment).
- **Future Enhancement**: Transition to Postgres database for persistent storage.

## Technical Requirements
- Programming Language: Java 21
- Framework: Spring Boot
- Dependency Injection: Lombok for entity and tool classes
- Logging: SLF4J with Log4j2 or Intercept logging
- Build Tool: Groovy with Gradle
- Server: Embedded Tomcat or external Tomcat
- Data Storage:
  - **Current**: In-memory Java List
  - **Future**: Postgres database

## Architecture
- **Model**: `ToDoItem` entity with fields: `id`, `description`, `status`.
- **Controller**: REST endpoints for CRUD operations.
- **Service**: Business logic handling operations with logging.
- **Repository**: In-memory data store initially, with Postgres repository later.

## Future Enhancements
- Replace in-memory list with Postgres repository.
- Add user authentication.
- Implement search and filtering features.