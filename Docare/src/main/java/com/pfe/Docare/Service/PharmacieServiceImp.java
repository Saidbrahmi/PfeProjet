package com.pfe.Docare.Service;

import com.pfe.Docare.Entite.Pharmacie;
import com.pfe.Docare.Repositorie.PharmacieRepositorie;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service

public class PharmacieServiceImp implements PharmacieService {
    @Autowired
    PharmacieRepositorie pharmacieRepositorie;

    @Override
    public Pharmacie ajouterPharmacie(Pharmacie pharmacie) {
        return pharmacieRepositorie.save(pharmacie);
    }

    @Override
    public Pharmacie modifierPharmacie(Pharmacie pharmacie, Long id) {
        return pharmacieRepositorie.save(pharmacie);
    }

    @Override
    public void suprimerPharmacie(Long id) {
        pharmacieRepositorie.deleteById(id);

    }

    @Override
    public Optional<Pharmacie> afficherPharmacieById(Long id) {
        return pharmacieRepositorie.findById(id);
    }

    @Override
    public List<Pharmacie> afficherPharmacie() {
        return pharmacieRepositorie.findAll();
    }

    @Override
    public Optional<Pharmacie> findPharmacieById(Long id) {
        return pharmacieRepositorie.findById(id);
    }


}
