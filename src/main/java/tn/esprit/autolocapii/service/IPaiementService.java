package tn.esprit.autolocapii.service;

import java.util.List;
import tn.esprit.autolocapii.domain.Paiement;

public interface IPaiementService {
    Paiement findById(Long id);
    List<Paiement> findAll();
}

