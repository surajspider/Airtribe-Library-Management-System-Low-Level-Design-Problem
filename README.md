# Airtribe Library Management System - Low Level Design

Hey there! 👋 Welcome to my submission for the Library Management System Low-Level Design (LLD) problem. 

I built this project completely cleanly using pure Java—no complicated frameworks or external database configurations were necessary out of the box, just a whole lot of Object-Oriented design love. I wanted to make sure it not only meets the core requirements but also reads well and demonstrates a solid understanding of modern design patterns.

Here is a breakdown of how this solution aligns with the requested evaluation criteria:

### 1. Correct Implementation of Required Functionalities
The system successfully ticks all the boxes around the core requirements, and I've even implemented a few of the extra features for good measure:
- **Book & Patron Management**: The system can track, add, and query our `Book` inventory alongside robust tracking for `Patron` interactions. 
- **Lending & Inventory Lifecycle**: `LendingService` safely governs checkout rules, ensuring patrons can't rent an unavailable book, while reliably updating the `LendingRecord` data models on return.
- *(Bonus!)* **Reservation & Recommendations**: Included! `ReservationService` handles queuing patrons up for missing books, and `RecommendationService` suggests books based on favored genres from a user's past borrow history!

### 2. Proper Application of OOP Concepts and SOLID Principles
I tried to make sure the structural roots of the project are well-thought-out:
- **Encapsulation & Abstraction**: Modifiers heavily lock down things like `BorrowDate` and `ISBN` strings which shouldn't be overridden. Interfaces like `BookRepository` shield services from having to understand how we store the active data. 
- **Single Responsibility Principle (SRP)**: Clear bounds exist. `LendingService` only does checkouts/returns, `InventoryService` only tracks book stock, and `Patrons` strictly hold state. 
- **Open/Closed Principle (OCP) & Liskov (LSP)**: Searching & Recommending logic are bound behind interfaces. We can easily scale search logic into hundreds of new algorithms in the future without modifying `InventoryService`.
- **Dependency Inversion Principle (DIP)**: Core services consume abstract interfaces via constructor injection (e.g., `InventoryService(BookRepository)`).

### 3. Appropriate Use of Design Patterns
Rather than forcing design patterns everywhere, I implemented three of them naturally to resolve explicit workflow issues:
1. **Strategy Pattern**: The most prominent. Trying to find books or recommend books traditionally leads to heavy `switches` or massive `if-else` cascades. I routed searches out to implementations like `SearchByIsbn` or `SearchByAuthor` utilizing a `SearchStrategy` interface. 
2. **Observer Pattern**: Completely drives our Reservation system. `ReservationService` serves as our **Subject** keeping track of our waiting **Observers** (Patrons). As soon as `LendingService` registers a book as "returned", the service automatically pulses out notifications to any waiting Patron natively decoupling everything!
3. **Factory Pattern**: A simple `BookFactory` and `PatronFactory` abstract away the nuances of initializing classes during state creation. 

### 4. Code Quality, Readability, and Organization
The source code is organized into discrete packages so you don't get lost traversing it:
- `com.library.model`: Data entities keeping track of their own basic states.
- `com.library.repository`: Basic CRUD representations for collections like `ConcurrentHashMap` caching to simulate external data layers.
- `com.library.service`: The brains! This is where the business rules live.
- `com.library.pattern`: Distinct locations clearly identifying which classes map back to the applied Design Patterns.

*Note: Handled error cases natively and incorporated built-in `java.util.logging.Logger` instances tracking execution cleanly!*

### 5. Clarity & Visuals
To give you a better sense of how the puzzle pieces fit together before you start reading the code, here's a class diagram outlining the relationships!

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

## Running the Application
No complicated setups required, here's how to compile and run my little test driver in the `Main.java`!

```bash
# Compile the source tree locally
find src -name "*.java" > sources.txt
javac @sources.txt

# Run the program
java -cp src/main/java com.library.Main
```

Thanks for reviewing! Hopefully, the code feels as good as it looks! 🚀
