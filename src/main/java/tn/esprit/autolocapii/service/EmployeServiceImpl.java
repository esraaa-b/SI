package tn.esprit.autolocapii.service;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autolocapii.domain.Employe;
import tn.esprit.autolocapii.exception.ResourceNotFoundException;
import tn.esprit.autolocapii.repository.IEmployeRepository;

@Service
@RequiredArgsConstructor
public class EmployeServiceImpl implements IEmployeService {
    private final IEmployeRepository employeRepository;

    @Override
    public Employe create(Employe employe) {
        if (employe == null) throw new IllegalArgumentException("Employe est obligatoire");
        if (employe.getIdEmploye() != null) throw new IllegalArgumentException("Un nouvel élément ne doit pas avoir d'identifiant");
        valider(employe);
        return employeRepository.save(employe);
    }

    @Override
    public Employe findById(Long id) {
        return employeRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Employe", id));
    }

    @Override
    public List<Employe> findAll() { return employeRepository.findAll(); }

    @Override
    public Employe update(Long id, Employe employe) {
        if (employe == null) throw new IllegalArgumentException("Employe est obligatoire");
        Employe existant = findById(id);
        valider(employe);
        if (employe.getNom() != null) {
            existant.setNom(employe.getNom());
        }
        if (employe.getPrenom() != null) {
            existant.setPrenom(employe.getPrenom());
        }
        if (employe.getRole() != null) {
            existant.setRole(employe.getRole());
        }
        return employeRepository.save(existant);
    }

    @Override
    public void deleteById(Long id) {
        if (!employeRepository.existsById(id)) throw new ResourceNotFoundException("Employe", id);
        employeRepository.deleteById(id);
    }

    private void valider(Employe value) {
        if (value.getNom() == null || value.getNom().isBlank()) {
            throw new IllegalArgumentException("nom est obligatoire");
        }
        if (value.getPrenom() == null || value.getPrenom().isBlank()) {
            throw new IllegalArgumentException("prenom est obligatoire");
        }
        if (value.getRole() == null) {
            throw new IllegalArgumentException("role est obligatoire");
        }
    }
}

