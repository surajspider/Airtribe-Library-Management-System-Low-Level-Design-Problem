package com.library.repository;

import com.library.model.Patron;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryPatronRepository implements PatronRepository {
    private final Map<String, Patron> store = new ConcurrentHashMap<>();

    @Override
    public void save(Patron patron) {
        store.put(patron.getId(), patron);
    }

    @Override
    public Optional<Patron> findById(String id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<Patron> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public void delete(String id) {
        store.remove(id);
    }
}
