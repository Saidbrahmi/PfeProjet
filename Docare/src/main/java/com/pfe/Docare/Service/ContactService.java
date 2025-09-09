package com.pfe.Docare.Service;

import com.pfe.Docare.Entite.Contact;


import java.util.List;



public interface ContactService {

    Contact envoyerMessage(Contact contact);
    List<Contact> getAllMessages();

    Contact getMessageById(Long id);

    void supprimerMessage(Long id);

    List<Contact> getMessagesByEmail(String email);
}
