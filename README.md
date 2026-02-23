# Library Management System (Java)

A console-based Library Management System demonstrating OOP, SOLID principles, and design patterns.

## Features

- Book management
  - Add, update, remove books
  - Search by title, author, ISBN
- Patron management
  - Add/update patrons
  - Track borrowing history
- Lending process
  - Checkout and return books
- Inventory management
  - View available vs borrowed books
- Optional extensions implemented
  - Multi-branch support and book transfer between branches
  - Reservation queue with availability notifications
  - Recommendation engine based on preferences and popularity

## Tech Stack

- Java 17
- Maven
- JUnit 5
- SLF4J + Logback

## Project Structure

- `/src/main/java/com/airtribe/library/model` - entities and enums
- `/src/main/java/com/airtribe/library/repository` - in-memory repositories
- `/src/main/java/com/airtribe/library/service` - core business logic
- `/src/main/java/com/airtribe/library/observer` - Observer pattern for notifications
- `/src/main/java/com/airtribe/library/recommendation` - Strategy pattern for recommendations
- `/src/main/java/com/airtribe/library/factory` - Factory for entity creation
- `/src/main/resources/logback.xml` - logging config

## Design Principles (SOLID)

- Single Responsibility: each service handles one domain concern (books, patrons, lending, reservations, etc.).
- Open/Closed: new recommendation algorithms can be added via `RecommendationStrategy` without changing existing service logic.
- Liskov Substitution: all `RecommendationStrategy` implementations are interchangeable.
- Interface Segregation: focused interfaces like `BookAvailabilityObserver` and `RecommendationStrategy`.
- Dependency Inversion: services depend on abstractions/constructors rather than concrete global state.

## Design Patterns Used

- Observer Pattern
  - `ReservationService` notifies registered `BookAvailabilityObserver` when returned books become available.
- Strategy Pattern
  - `RecommendationService` uses pluggable `RecommendationStrategy` implementations:
    - `PreferenceBasedRecommendationStrategy`
    - `PopularityBasedRecommendationStrategy`
- Factory Pattern
  - `LibraryEntityFactory` centralizes object creation for `Book`, `Patron`, and `Branch`.

## Class Diagram

```mermaid
classDiagram
    class Book {
      -String title
      -String author
      -String isbn
      -int publicationYear
      -String branchId
      -BookStatus status
    }

    class Patron {
      -String patronId
      -String name
      -String email
      -Set~String~ preferredAuthors
      -List~String~ borrowingHistory
    }

    class Branch {
      -String branchId
      -String name
      -Set~String~ inventoryIsbns
    }

    class BorrowRecord {
      -String isbn
      -String patronId
      -LocalDate checkoutDate
      -LocalDate returnDate
    }

    class BookService
    class PatronService
    class LendingService
    class InventoryService
    class BranchService
    class ReservationService
    class RecommendationService
    class LibraryService

    class RecommendationStrategy {
      <<interface>>
      +recommend(...)
    }
    class PreferenceBasedRecommendationStrategy
    class PopularityBasedRecommendationStrategy

    class BookAvailabilityObserver {
      <<interface>>
      +onBookAvailable(...)
    }
    class NotificationService

    class LibraryEntityFactory

    RecommendationStrategy <|.. PreferenceBasedRecommendationStrategy
    RecommendationStrategy <|.. PopularityBasedRecommendationStrategy
    BookAvailabilityObserver <|.. NotificationService

    LendingService --> BookService
    LendingService --> PatronService
    LendingService --> ReservationService
    RecommendationService --> RecommendationStrategy
    RecommendationService --> LendingService
    LibraryService --> BookService
    LibraryService --> BranchService
    BranchService --> BookService

    Patron "1" --> "*" BorrowRecord
    Book "1" --> "*" BorrowRecord
    Branch "1" --> "*" Book
```

## Build and Run

From project root:

```bash
cd library-management-system
mvn clean test
mvn exec:java
```

## Notes for Submission

1. Push this folder to a **public GitHub repository**.
2. Create a branch (for example: `codex/library-management-system`).
3. Open a Pull Request with:
   - Project overview
   - Screenshots/log output (optional)
   - Any assumptions
4. Share the repository URL and PR link in your submission.
