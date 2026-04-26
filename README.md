# Library Management System

This is a comprehensive Java-based Library Management System designed to demonstrate core Object-Oriented Programming (OOP) concepts, SOLID principles, and proven design patterns.

## Features

- **Book Management**: Add, remove, and update books. Supports complex searches.
- **Patron Management**: Register members, track borrowing history.
- **Lending Process**: Robust checkout/return mechanics ensuring inventory consistency.
- **Multi-branch Support**: Move logic tracking which branch a book currently resides in.
- **Reservation System**: Powered by the Observer pattern to notify patrons when unavailable books are returned.
- **Recommendation System**: Powered by the Strategy pattern to suggest relevant books based on a user's borrowing history's favored genres.

## Architecture & Design

### SOLID Principles Applied

1. **Single Responsibility Principle (SRP)**: Clear separation of models, repositories (data store), and services (business logic).
2. **Open/Closed Principle (OCP)**: New Search strategies (e.g., `SearchByPublishYear`) or Recommendation algorithms can be added without altering the core `InventoryService` or `RecommendationService`.
3. **Liskov Substitution Principle (LSP)**: Services interact with interfaces (e.g., `BookRepository`) allowing the `InMemoryBookRepository` to be swapped seamlessly if a database repository is later added.
4. **Interface Segregation Principle (ISP)**: Focused interfaces like `Subject` and `Observer` prevent components from depending on methods they DO NOT use.
5. **Dependency Inversion Principle (DIP)**: `LendingService` and `RecommendationService` depend on constructor-injected abstractions rather than concrete classes.

### Design Patterns Utilized

1. **Strategy Pattern**: Applied heavily in `SearchStrategy` (`SearchByTitle`, `SearchByAuthor`, `SearchByIsbn`) and `RecommendationStrategy`.
2. **Observer Pattern**: Facilitates the Reservation System. `ReservationService` implements `Subject` and maintains a queue of `Observer` (Patron) instances to notify them globally when books are returned.
3. **Factory Pattern**: Utility classes (`BookFactory`, `PatronFactory`) encapsulate constructor instantiation complexities, leading to consistent dummy-data mapping in `Main`.

## Execution Guide

This project is zero-dependency and utilizes Java's built-in APIs including `java.util.logging.Logger` to keep it portable without strict build tool reliance. 
*(A Maven `pom.xml` wrapper is provided if you want to extend it)*.

To execute via standard CLI:

```bash
# Compile
find src -name "*.java" > sources.txt
javac @sources.txt

# Execute Simulation
java -cp src/main/java com.library.Main
```

Alternatively, open the project in your IDE (IntelliJ IDEA, Eclipse) and run `com.library.Main`.

## Class Diagram

```mermaid
classDiagram
    %% Core Models
    class Book {
        -String isbn
        -String title
        -String author
        -Branch currentBranch
        -boolean isAvailable
        +isAvailable() boolean
    }
    class Patron {
        -String id
        -String name
        +update(String message)
        +addBorrowedBook(Book)
    }
    class Branch {
        -String id
        -String name
    }
    class LendingRecord {
        -String recordId
        -LocalDateTime borrowDate
        -LocalDateTime returnDate
    }

    Book "many" o-- "1" Branch : currentBranch
    LendingRecord "1" *-- "1" Book
    LendingRecord "1" *-- "1" Patron

    %% Observer Pattern
    class Observer {
        <<interface>>
        +update(String message)
    }
    class Subject {
        <<interface>>
        +registerObserver(Observer)
        +notifyObservers(String)
    }
    Patron ..|> Observer
    ReservationService ..|> Subject
    ReservationService "1" o-- "many" Observer : tracks

    %% Strategy Pattern
    class SearchStrategy {
        <<interface>>
        +search(List~Book~, String)
    }
    class SearchByTitle { ... }
    class SearchByAuthor { ... }
    SearchByTitle ..|> SearchStrategy
    SearchByAuthor ..|> SearchStrategy

    class RecommendationStrategy {
        <<interface>>
        +recommend(Patron, List~Book~)
    }
    class BorrowingHistoryRecommendationStrategy { ... }
    BorrowingHistoryRecommendationStrategy ..|> RecommendationStrategy

    %% Repositories and Services
    class BookRepository { <<interface>> }
    class PatronRepository { <<interface>> }
    class InMemoryBookRepository { ... }
    
    BookRepository ..|> InMemoryBookRepository
    
    class InventoryService {
        +addBook(Book)
        +searchBooks(SearchStrategy, String)
    }
    class LendingService {
        +checkoutBook(Book, Patron)
        +returnBook(Book, Patron)
    }
    class RecommendationService {
        +getRecommendations(Patron)
    }

    InventoryService "1" o-- "1" BookRepository
    LendingService "1" o-- "1" ReservationService
    RecommendationService "1" o-- "1" RecommendationStrategy
```
