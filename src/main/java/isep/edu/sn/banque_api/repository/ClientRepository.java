package isep.edu.sn.banque_api.repository;

import isep.edu.sn.banque_api.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
}
