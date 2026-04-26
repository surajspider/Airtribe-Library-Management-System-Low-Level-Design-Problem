package com.library.service;

import com.library.model.Patron;
import com.library.repository.PatronRepository;

public class PatronManagementService {
    private final PatronRepository patronRepository;

    public PatronManagementService(PatronRepository patronRepository) {
        this.patronRepository = patronRepository;
    }

    public void registerPatron(Patron patron) {
        patronRepository.save(patron);
    }

    public void updatePatronContactInfo(String patronId, String newContactInfo) {
        patronRepository.findById(patronId).ifPresent(patron -> {
            patron.setContactInfo(newContactInfo);
            patronRepository.save(patron);
        });
    }

    public Patron getPatron(String id) {
        return patronRepository.findById(id).orElse(null);
    }
}
