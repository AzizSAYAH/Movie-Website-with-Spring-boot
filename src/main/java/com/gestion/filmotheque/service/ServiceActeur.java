package com.gestion.filmotheque.service;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import com.gestion.filmotheque.entities.Acteur;
import com.gestion.filmotheque.repository.ActeurRepository;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ServiceActeur implements IServiceActeur {

    private final ActeurRepository acteurRepository;

    @Override
    public Acteur createActeur(Acteur acteur) {
        return acteurRepository.save(acteur);
    }

    @Override
    public Acteur findActeurById(int id) {
        return acteurRepository.findById(id).orElse(null);
    }

    @Override
    public List<Acteur> findAllActeurs() {
        return acteurRepository.findAll();
    }

    @Override
    public Acteur updateActeur(Acteur acteur) {
        return acteurRepository.save(acteur);
    }

    @Override
    public void deleteActeur(int id) {
        acteurRepository.deleteById(id);
    }

    // Implementation of the new method
    @Override
    public List<Acteur> findActeursByIds(List<Integer> ids) {
        return acteurRepository.findAllById(ids);
    }
}
