package com.library.service;

import com.library.model.Book;
import com.library.pattern.observer.Observer;
import com.library.pattern.observer.Subject;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ReservationService implements Subject {
    // Map Book ISBN to a list of waiting Patrons (Observers)
    private final Map<String, List<Observer>> reservations = new ConcurrentHashMap<>();

    public void reserveBook(Book book, Observer patronObserver) {
        reservations.computeIfAbsent(book.getIsbn(), k -> new ArrayList<>()).add(patronObserver);
        System.out.println("Reservation added for book: " + book.getTitle());
    }

    public void notifyBookAvailable(Book book) {
        List<Observer> waitingPatrons = reservations.get(book.getIsbn());
        if (waitingPatrons != null && !waitingPatrons.isEmpty()) {
            String message = "The book '" + book.getTitle() + "' is now available!";
            for (Observer observer : waitingPatrons) {
                observer.update(message);
            }
            waitingPatrons.clear();
        }
    }

    @Override
    public void registerObserver(Observer observer) {
        // Here we handle it per book instead of globally, handled in reserveBook.
    }

    @Override
    public void removeObserver(Observer observer) {
        reservations.values().forEach(list -> list.remove(observer));
    }

    @Override
    public void notifyObservers(String message) {
        // To be used by specific book availability
    }
}
