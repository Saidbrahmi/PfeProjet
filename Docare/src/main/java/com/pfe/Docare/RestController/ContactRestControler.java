package com.pfe.Docare.RestController;

import com.pfe.Docare.Entite.Contact;
import com.pfe.Docare.Service.ContactService;
import com.pfe.Docare.Service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value="/contact")
@CrossOrigin("*")


public class ContactRestControler {

    @Autowired
    private ContactService contactService;
    @Autowired
    NotificationService notificationService;



    @RequestMapping(method = RequestMethod.GET)
    public List<Contact> getAllMessages() {
        return contactService.getAllMessages();
    }


    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public Contact getMessageById(@PathVariable Long id) {
        return contactService.getMessageById(id);
    }


    @RequestMapping(value = "/email/{email}", method = RequestMethod.GET)
    public List<Contact> getMessagesByEmail(@PathVariable String email) {
        return contactService.getMessagesByEmail(email);
    }


    @RequestMapping(method = RequestMethod.POST)
    public Contact envoyerMessage(@RequestBody Contact contact) {
        Contact savedContact = contactService.envoyerMessage(contact);
        notificationService.createNotification(
                "📨 Nouveau message de " + contact.getNom() + " - Sujet : " + contact.getSujet(),
                "CONTACT"
        );

        return savedContact;
    }
    @RequestMapping( method = RequestMethod.DELETE,value = "/{id}")
    public void supprimerMessage(@PathVariable Long id) {
        contactService.supprimerMessage(id);
    }




}
