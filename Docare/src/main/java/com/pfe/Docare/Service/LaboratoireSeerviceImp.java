package com.pfe.Docare.Service;

import com.pfe.Docare.Entite.Laboratoire;
import com.pfe.Docare.Entite.Pharmacie;
import com.pfe.Docare.Repositorie.LaboratoireRepositorie;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service

public class LaboratoireSeerviceImp implements LaboratoireService{
    @Autowired
    LaboratoireRepositorie laboratoireRepositorie;

    @Override
    public Laboratoire ajouterLaboratoire(Laboratoire laboratoire) {
        return laboratoireRepositorie.save(laboratoire);
    }

    @Override
    public Laboratoire modifierLaboratoire(Laboratoire laboratoire, Long id) {
        return laboratoireRepositorie.save(laboratoire);
    }

    @Override
    public void supprimerLaboratoire(Long id) {
        laboratoireRepositorie.deleteById(id);

    }

    @Override
    public Optional<Laboratoire> findLaboratoireById(Long id) {
        return laboratoireRepositorie.findById(id);
    }

    @Override
    public List<Laboratoire> afficherLaboratoire() {
        return laboratoireRepositorie.findAll();
    }




}
