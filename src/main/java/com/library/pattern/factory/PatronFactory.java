package com.library.pattern.factory;

import com.library.model.Patron;

public class PatronFactory {
    public static Patron createPatron(String id, String name, String contactInfo) {
        return new Patron(id, name, contactInfo);
    }
}
