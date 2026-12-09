package tn.esprit.autolocapii.service;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autolocapii.domain.Client;
import tn.esprit.autolocapii.exception.ResourceNotFoundException;
import tn.esprit.autolocapii.repository.IClientRepository;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements IClientService {
    private final IClientRepository clientRepository;

    @Override
    public Client create(Client client) {
        if (client == null) throw new IllegalArgumentException("Client est obligatoire");
        if (client.getIdClient() != null) throw new IllegalArgumentException("Un nouvel élément ne doit pas avoir d'identifiant");
        valider(client);
        return clientRepository.save(client);
    }

    @Override
    public Client findById(Long id) {
        return clientRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Client", id));
    }

    @Override
    public List<Client> findAll() { return clientRepository.findAll(); }

    @Override
    public Client update(Long id, Client client) {
        if (client == null) throw new IllegalArgumentException("Client est obligatoire");
        Client existant = findById(id);
        valider(client);
        if (client.getNom() != null) {
            existant.setNom(client.getNom());
        }
        if (client.getPrenom() != null) {
            existant.setPrenom(client.getPrenom());
        }
        if (client.getEmail() != null) {
            existant.setEmail(client.getEmail());
        }
        if (client.getTelephone() != null) {
            existant.setTelephone(client.getTelephone());
        }
        if (client.getNumPermis() != null) {
            existant.setNumPermis(client.getNumPermis());
        }
        if (client.getDateInscription() != null) {
            existant.setDateInscription(client.getDateInscription());
        }
        return clientRepository.save(existant);
    }

    @Override
    public void deleteById(Long id) {
        if (!clientRepository.existsById(id)) throw new ResourceNotFoundException("Client", id);
        clientRepository.deleteById(id);
    }

    private void valider(Client value) {
        if (value.getNom() == null || value.getNom().isBlank()) {
            throw new IllegalArgumentException("nom est obligatoire");
        }
        if (value.getPrenom() == null || value.getPrenom().isBlank()) {
            throw new IllegalArgumentException("prenom est obligatoire");
        }
        if (value.getEmail() == null || value.getEmail().isBlank()) {
            throw new IllegalArgumentException("email est obligatoire");
        }
        if (value.getTelephone() == null || value.getTelephone().isBlank()) {
            throw new IllegalArgumentException("telephone est obligatoire");
        }
        if (value.getNumPermis() == null || value.getNumPermis().isBlank()) {
            throw new IllegalArgumentException("numPermis est obligatoire");
        }
        if (value.getDateInscription() == null) {
            throw new IllegalArgumentException("dateInscription est obligatoire");
        }
        if (value.getDateInscription() == null) {
            throw new IllegalArgumentException("dateInscription est obligatoire");
        }
    }
}

