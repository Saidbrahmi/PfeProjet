package com.pfe.Docare.Repositorie;

import com.pfe.Docare.Entite.Contact;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ContactRepositorie extends JpaRepository<Contact,Long> {
    List<Contact> findByEmail(String email);
}
