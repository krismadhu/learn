# CLAUDE.md
This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Common Development Tasks
### Build & Run
- **Build**: `gradle build` - Compiles the application and resolves dependencies
- **Run**: `gradle bootRun` - Starts the embedded Tomcat server (port 8080 by default)
- **Test**: Add JUnit 5 tests under `src/test/java` and run with `gradle test`

### Project Structure
- **Core Layers**:
  1. **Controller**: REST endpoints in `/todo` (add/edit/delete/retrieve)
  2. **Service**: Business logic in `ToDoService` (manages `ArrayList<ToDoItem>`)
  3. **Model**: `ToDoItem` entity with Lombok annotations
- **Data Flow**: REST → Service → In-Memory List → Logging

### Logging
- Uses **Log4j2** with filters/intercept capabilities
- Add `log4j2.xml` in `src/main/resources/` to configure filtered logging
- Logging levels: INFO (business actions), DEBUG (detailed tracing), ERROR (exceptions)

## Architecture Notes
- **Initial Storage**: Java `ArrayList<ToDoItem>` (resets on restart)
- **Future Migration**: Replace `items` in `ToDoService` with Postgres repository
- **REST Endpoints**:
  - `POST /todo` - Add item
  - `GET /todo` - List all items
  - `GET /todo/{id}` - Get item by ID
  - `PUT /todo/{id}` - Edit item
  - `DELETE /todo/{id}` - Remove item

## Key Dependencies
- `spring-boot-starter-web`: REST API framework
- `lombok`: Reduce boilerplate code
- `log4j2`: Filtered/intercept logging
- `postgresql`: Future persistence layer

## Future Enhancements
1. Add **Postgres migration** by replacing in-memory storage
2. Implement **validation** for input data
3. Add **security** (authentication/authorization)
4. Add **unit/integration tests** under `src/test/`