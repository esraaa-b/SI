package tn.esprit.autolocapii.service;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autolocapii.domain.Contrat;
import tn.esprit.autolocapii.exception.ResourceNotFoundException;
import tn.esprit.autolocapii.repository.IContratRepository;

@Service
@RequiredArgsConstructor
public class ContratServiceImpl implements IContratService {
    private final IContratRepository contratRepository;

    @Override
    public Contrat create(Contrat contrat) {
        if (contrat == null) throw new IllegalArgumentException("Contrat est obligatoire");
        if (contrat.getIdContrat() != null) throw new IllegalArgumentException("Un nouvel élément ne doit pas avoir d'identifiant");
        valider(contrat);
        return contratRepository.save(contrat);
    }

    @Override
    public Contrat findById(Long id) {
        return contratRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Contrat", id));
    }

    @Override
    public List<Contrat> findAll() { return contratRepository.findAll(); }

    @Override
    public Contrat update(Long id, Contrat contrat) {
        if (contrat == null) throw new IllegalArgumentException("Contrat est obligatoire");
        Contrat existant = findById(id);
        valider(contrat);
        if (contrat.getDateSignature() != null) {
            existant.setDateSignature(contrat.getDateSignature());
        }
        if (contrat.getMontantTotal() != null) {
            existant.setMontantTotal(contrat.getMontantTotal());
        }
        existant.setValide(contrat.isValide());
        return contratRepository.save(existant);
    }

    @Override
    public void deleteById(Long id) {
        if (!contratRepository.existsById(id)) throw new ResourceNotFoundException("Contrat", id);
        contratRepository.deleteById(id);
    }

    private void valider(Contrat value) {
        if (value.getDateSignature() == null) {
            throw new IllegalArgumentException("dateSignature est obligatoire");
        }
        if (value.getMontantTotal() != null && value.getMontantTotal().compareTo(java.math.BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("montantTotal ne peut pas être négatif");
        }
    }
}

