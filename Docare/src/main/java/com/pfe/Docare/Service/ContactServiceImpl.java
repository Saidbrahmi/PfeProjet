package com.pfe.Docare.Service;

import com.pfe.Docare.Entite.Contact;
import com.pfe.Docare.Repositorie.ContactRepositorie;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ContactServiceImpl implements ContactService{

    @Autowired
    ContactRepositorie contactRepositorie;
    @Override
    public Contact envoyerMessage(Contact contact) {
        return contactRepositorie.save(contact);
    }

    @Override
    public List<Contact> getAllMessages() {
        return contactRepositorie.findAll();
    }

    @Override
    public Contact getMessageById(Long id) {
        return contactRepositorie.findById(id)
                .orElseThrow(() -> new RuntimeException("Contact non trouvé avec l'id : " + id));
    }

    @Override
    public void supprimerMessage(Long id) {
        if (!contactRepositorie.existsById(id)) {
            throw new RuntimeException("Contact non trouvé avec l'id : " + id);
        }
        contactRepositorie.deleteById(id);
    }

    @Override
    public List<Contact> getMessagesByEmail(String email) {
        return contactRepositorie.findByEmail(email);
    }
}
