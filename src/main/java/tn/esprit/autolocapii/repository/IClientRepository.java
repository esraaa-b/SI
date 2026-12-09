package tn.esprit.autolocapii.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autolocapii.domain.Client;

public interface IClientRepository extends JpaRepository<Client, Long> {
}
