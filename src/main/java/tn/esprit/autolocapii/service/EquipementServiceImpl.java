package tn.esprit.autolocapii.service;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autolocapii.domain.Equipement;
import tn.esprit.autolocapii.exception.ResourceNotFoundException;
import tn.esprit.autolocapii.repository.IEquipementRepository;

@Service
@RequiredArgsConstructor
public class EquipementServiceImpl implements IEquipementService {
    private final IEquipementRepository equipementRepository;

    @Override
    public Equipement create(Equipement equipement) {
        if (equipement == null) throw new IllegalArgumentException("Equipement est obligatoire");
        if (equipement.getIdEquipement() != null) throw new IllegalArgumentException("Un nouvel élément ne doit pas avoir d'identifiant");
        valider(equipement);
        return equipementRepository.save(equipement);
    }

    @Override
    public Equipement findById(Long id) {
        return equipementRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Equipement", id));
    }

    @Override
    public List<Equipement> findAll() { return equipementRepository.findAll(); }

    @Override
    public Equipement update(Long id, Equipement equipement) {
        if (equipement == null) throw new IllegalArgumentException("Equipement est obligatoire");
        Equipement existant = findById(id);
        valider(equipement);
        if (equipement.getLibelle() != null) {
            existant.setLibelle(equipement.getLibelle());
        }
        return equipementRepository.save(existant);
    }

    @Override
    public void deleteById(Long id) {
        if (!equipementRepository.existsById(id)) throw new ResourceNotFoundException("Equipement", id);
        equipementRepository.deleteById(id);
    }

    private void valider(Equipement value) {
        if (value.getLibelle() == null || value.getLibelle().isBlank()) {
            throw new IllegalArgumentException("libelle est obligatoire");
        }
    }
}

