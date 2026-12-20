
package com.library.service;

import java.util.ArrayList;
import java.util.List;

import com.library.model.Patron;

public class PatronService {

    private List<Patron> patrons;

    public PatronService() {
        this.patrons = new ArrayList<>();
    }

    // Register new patron
    public void addPatron(Patron patron) {

        if (searchById(patron.getPatronId()) != null) {
            System.out.println("Patron ID already exists.");
            return;
        }

        patrons.add(patron);

        System.out.println("Patron registered successfully.");
    }

    // Remove patron
    public boolean removePatron(int patronId) {

        return patrons.removeIf(
            patron -> patron.getPatronId() == patronId
        );
    }

    // Update patron details
    public boolean updatePatron(int patronId, String name,
                                String email, String phoneNumber) {

        Patron patron = searchById(patronId);

        if (patron == null) {
            return false;
        }

        patron.setName(name);
        patron.setEmail(email);
        patron.setPhoneNumber(phoneNumber);

        return true;
    }

    // Search patron using ID
    public Patron searchById(int patronId) {

        for (Patron patron : patrons) {

            if (patron.getPatronId() == patronId) {
                return patron;
            }
        }

        return null;
    }

    // Search patron using email
    public Patron searchByEmail(String email) {

        for (Patron patron : patrons) {

            if (patron.getEmail().equalsIgnoreCase(email)) {
                return patron;
            }
        }

        return null;
    }

    // Get all patrons
    public List<Patron> getAllPatrons() {
        return new ArrayList<>(patrons);
    }
}
