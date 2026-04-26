package com.library.service;

import com.library.model.Book;
import com.library.model.LendingRecord;
import com.library.model.Patron;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.logging.Logger;

public class LendingService {
    private static final Logger logger = Logger.getLogger(LendingService.class.getName());
    
    private final ReservationService reservationService;
    private final List<LendingRecord> lendingRecords = new ArrayList<>();

    public LendingService(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    public boolean checkoutBook(Book book, Patron patron) {
        if (!book.isAvailable()) {
            logger.warning("Book '" + book.getTitle() + "' is currently not available for checkout.");
            return false;
        }
        
        book.setAvailable(false);
        patron.addBorrowedBook(book);
        
        LendingRecord record = new LendingRecord(UUID.randomUUID().toString(), book, patron, LocalDateTime.now());
        lendingRecords.add(record);
        
        logger.info("Book '" + book.getTitle() + "' checked out successfully by patron " + patron.getName() + ".");
        return true;
    }

    public boolean returnBook(Book book, Patron patron) {
        if (book.isAvailable()) {
            logger.warning("Book '" + book.getTitle() + "' is already available. Return failed.");
            return false;
        }

        book.setAvailable(true);
        patron.removeBorrowedBook(book);

        lendingRecords.stream()
                .filter(r -> r.getBook().equals(book) && r.getPatron().equals(patron) && r.getReturnDate() == null)
                .findFirst()
                .ifPresent(r -> r.setReturnDate(LocalDateTime.now()));

        logger.info("Book '" + book.getTitle() + "' returned successfully by patron " + patron.getName() + ".");

        // Notify waiting patrons using Observer pattern via ReservationService
        reservationService.notifyBookAvailable(book);
        
        return true;
    }
}
