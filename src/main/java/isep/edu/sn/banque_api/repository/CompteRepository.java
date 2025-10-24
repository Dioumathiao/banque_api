package isep.edu.sn.banque_api.repository;


import isep.edu.sn.banque_api.entity.Compte;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CompteRepository extends JpaRepository<Compte, Long> {
    Optional<Compte> findByRib(String rib);

    boolean existsByRib(String rib);
}

