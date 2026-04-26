package com.library;

import com.library.model.Book;
import com.library.model.Branch;
import com.library.model.Patron;
import com.library.pattern.factory.BookFactory;
import com.library.pattern.factory.PatronFactory;
import com.library.pattern.strategy.BorrowingHistoryRecommendationStrategy;
import com.library.pattern.strategy.SearchByTitle;
import com.library.repository.BookRepository;
import com.library.repository.InMemoryBookRepository;
import com.library.repository.InMemoryPatronRepository;
import com.library.repository.PatronRepository;
import com.library.service.InventoryService;
import com.library.service.LendingService;
import com.library.service.PatronManagementService;
import com.library.service.RecommendationService;
import com.library.service.ReservationService;
import java.util.logging.Logger;

import java.util.List;

public class Main {
    private static final Logger logger = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        logger.info("Initializing Library Management System...");

        // 1. Initialize Repositories
        BookRepository bookRepo = new InMemoryBookRepository();
        PatronRepository patronRepo = new InMemoryPatronRepository();

        // 2. Initialize Services
        InventoryService inventoryService = new InventoryService(bookRepo);
        PatronManagementService patronService = new PatronManagementService(patronRepo);
        ReservationService reservationService = new ReservationService();
        LendingService lendingService = new LendingService(reservationService);
        RecommendationService recommendationService = new RecommendationService(bookRepo, new BorrowingHistoryRecommendationStrategy());

        // 3. Setup Dummy Data via Factory
        Branch mainBranch = new Branch("BR01", "Central Library", "Downtown");
        Branch northBranch = new Branch("BR02", "North Side Library", "Uptown");

        Book book1 = BookFactory.createBook("978-0134685991", "Effective Java", "Joshua Bloch", 2018, "Programming", mainBranch);
        Book book2 = BookFactory.createBook("978-0201633610", "Design Patterns", "Erich Gamma", 1994, "Programming", mainBranch);
        Book book3 = BookFactory.createBook("978-0132350884", "Clean Code", "Robert C. Martin", 2008, "Programming", northBranch);
        Book book4 = BookFactory.createBook("978-0596007126", "Head First Design Patterns", "Eric Freeman", 2004, "Programming", mainBranch);
        Book book5 = BookFactory.createBook("978-0321356680", "Effective C++", "Scott Meyers", 2005, "Programming", northBranch);

        inventoryService.addBook(book1);
        inventoryService.addBook(book2);
        inventoryService.addBook(book3);
        inventoryService.addBook(book4);
        inventoryService.addBook(book5);

        Patron patron1 = PatronFactory.createPatron("P001", "Alice Smith", "alice@example.com");
        Patron patron2 = PatronFactory.createPatron("P002", "Bob Jones", "bob@example.com");
        
        patronService.registerPatron(patron1);
        patronService.registerPatron(patron2);

        // 4. Simulate Lending Process
        logger.info("\n--- Simulate Checkout ---");
        lendingService.checkoutBook(book1, patron1); // Alice checks out Effective Java
        lendingService.checkoutBook(book2, patron1); // Alice checks out Design Patterns

        logger.info("\n--- Attempting Checkout of Unavailable Book ---");
        boolean checkoutSuccess = lendingService.checkoutBook(book1, patron2); // Bob tries to check out Effective Java
        if (!checkoutSuccess) {
            logger.info("Book is unavailable. Bob reserves it.");
            // 5. Observer Pattern Simulation
            reservationService.reserveBook(book1, patron2);
        }

        logger.info("\n--- Return and Notification ---");
        // Alice returns Effective Java, which triggers notification to Bob
        lendingService.returnBook(book1, patron1);

        // 6. Strategy Pattern: Search
        logger.info("\n--- Strategy Pattern: Search Books by Title ---");
        List<Book> searchResults = inventoryService.searchBooks(new SearchByTitle(), "design");
        searchResults.forEach(b -> logger.info("Found: " + b.getTitle()));

        // 7. Strategy Pattern: Recommendations
        logger.info("\n--- Recommendation System ---");
        // Alice borrowed 'Effective Java' (Programming) and 'Design Patterns' (Programming)
        List<Book> recommendations = recommendationService.getRecommendations(patron1);
        logger.info("Recommendations for Alice:");
        recommendations.forEach(r -> logger.info("- " + r.getTitle()));

        logger.info("\nLibrary Management System Shutdown.");
    }
}
