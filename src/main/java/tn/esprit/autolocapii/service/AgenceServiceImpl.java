package tn.esprit.autolocapii.service;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autolocapii.domain.Agence;
import tn.esprit.autolocapii.exception.ResourceNotFoundException;
import tn.esprit.autolocapii.repository.IAgenceRepository;

@Service
@RequiredArgsConstructor
public class AgenceServiceImpl implements IAgenceService {
    private final IAgenceRepository agenceRepository;

    @Override
    public Agence create(Agence agence) {
        if (agence == null) throw new IllegalArgumentException("Agence est obligatoire");
        if (agence.getIdAgence() != null) throw new IllegalArgumentException("Un nouvel élément ne doit pas avoir d'identifiant");
        valider(agence);
        return agenceRepository.save(agence);
    }

    @Override
    public Agence findById(Long id) {
        return agenceRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Agence", id));
    }

    @Override
    public List<Agence> findAll() { return agenceRepository.findAll(); }

    @Override
    public Agence update(Long id, Agence agence) {
        if (agence == null) throw new IllegalArgumentException("Agence est obligatoire");
        Agence existant = findById(id);
        valider(agence);
        if (agence.getNom() != null) {
            existant.setNom(agence.getNom());
        }
        if (agence.getVille() != null) {
            existant.setVille(agence.getVille());
        }
        if (agence.getAdresse() != null) {
            existant.setAdresse(agence.getAdresse());
        }
        if (agence.getTelephone() != null) {
            existant.setTelephone(agence.getTelephone());
        }
        return agenceRepository.save(existant);
    }

    @Override
    public void deleteById(Long id) {
        if (!agenceRepository.existsById(id)) throw new ResourceNotFoundException("Agence", id);
        agenceRepository.deleteById(id);
    }

    private void valider(Agence value) {
        if (value.getNom() == null || value.getNom().isBlank()) {
            throw new IllegalArgumentException("nom est obligatoire");
        }
        if (value.getVille() == null || value.getVille().isBlank()) {
            throw new IllegalArgumentException("ville est obligatoire");
        }
        if (value.getAdresse() == null || value.getAdresse().isBlank()) {
            throw new IllegalArgumentException("adresse est obligatoire");
        }
        if (value.getTelephone() == null || value.getTelephone().isBlank()) {
            throw new IllegalArgumentException("telephone est obligatoire");
        }
    }
}

