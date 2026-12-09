package tn.esprit.autolocapii.service;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autolocapii.domain.Vehicule;
import tn.esprit.autolocapii.exception.ResourceNotFoundException;
import tn.esprit.autolocapii.repository.IVehiculeRepository;

@Service
@RequiredArgsConstructor
public class VehiculeServiceImpl implements IVehiculeService {
    private final IVehiculeRepository vehiculeRepository;

    @Override
    public Vehicule create(Vehicule vehicule) {
        if (vehicule == null) throw new IllegalArgumentException("Vehicule est obligatoire");
        if (vehicule.getIdVehicule() != null) throw new IllegalArgumentException("Un nouvel élément ne doit pas avoir d'identifiant");
        valider(vehicule);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule findById(Long id) {
        return vehiculeRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Vehicule", id));
    }

    @Override
    public List<Vehicule> findAll() { return vehiculeRepository.findAll(); }

    @Override
    public Vehicule update(Long id, Vehicule vehicule) {
        if (vehicule == null) throw new IllegalArgumentException("Vehicule est obligatoire");
        Vehicule existant = findById(id);
        valider(vehicule);
        if (vehicule.getImmatriculation() != null) {
            existant.setImmatriculation(vehicule.getImmatriculation());
        }
        if (vehicule.getMarque() != null) {
            existant.setMarque(vehicule.getMarque());
        }
        if (vehicule.getModele() != null) {
            existant.setModele(vehicule.getModele());
        }
        if (vehicule.getCategorie() != null) {
            existant.setCategorie(vehicule.getCategorie());
        }
        if (vehicule.getTarifJournalier() != null) {
            existant.setTarifJournalier(vehicule.getTarifJournalier());
        }
        if (vehicule.getStatut() != null) {
            existant.setStatut(vehicule.getStatut());
        }
        return vehiculeRepository.save(existant);
    }

    @Override
    public void deleteById(Long id) {
        if (!vehiculeRepository.existsById(id)) throw new ResourceNotFoundException("Vehicule", id);
        vehiculeRepository.deleteById(id);
    }

    private void valider(Vehicule value) {
        if (value.getImmatriculation() == null || value.getImmatriculation().isBlank()) {
            throw new IllegalArgumentException("immatriculation est obligatoire");
        }
        if (value.getMarque() == null || value.getMarque().isBlank()) {
            throw new IllegalArgumentException("marque est obligatoire");
        }
        if (value.getModele() == null || value.getModele().isBlank()) {
            throw new IllegalArgumentException("modele est obligatoire");
        }
        if (value.getCategorie() == null || value.getStatut() == null) {
            throw new IllegalArgumentException("categorie et statut sont obligatoires");
        }
        if (value.getTarifJournalier() == null) {
            throw new IllegalArgumentException("tarifJournalier est obligatoire");
        }
        if (value.getCategorie() == null) {
            throw new IllegalArgumentException("categorie est obligatoire");
        }
        if (value.getStatut() == null) {
            throw new IllegalArgumentException("statut est obligatoire");
        }
        if (value.getTarifJournalier() != null && value.getTarifJournalier().compareTo(java.math.BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("tarifJournalier ne peut pas être négatif");
        }
    }
}

