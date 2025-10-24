package isep.edu.sn.banque_api.service;

import isep.edu.sn.banque_api.entity.Client;
import isep.edu.sn.banque_api.entity.Compte;
import isep.edu.sn.banque_api.repository.ClientRepository;
import isep.edu.sn.banque_api.repository.CompteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BanqueServiceImpl implements BanqueService {

    private final ClientRepository clientRepository;
    private final CompteRepository compteRepository;

    @Override
    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }

    @Override
    public Compte getSolde(String rib) {
        return compteRepository.findByRib(rib)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Compte non trouvé"));
    }

    @Override
    public Compte createCompte(Compte compte) {
        if (compteRepository.existsByRib(compte.getRib())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "RIB déjà existant");
        }
        return compteRepository.save(compte);
    }

    @Override
    public void transfert(String ribSource, String ribDestination, double montant) {
        Compte source = compteRepository.findByRib(ribSource)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Compte source introuvable"));
        Compte destination = compteRepository.findByRib(ribDestination)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Compte destination introuvable"));

        if (source.getSolde() < montant) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Solde insuffisant");
        }

        source.setSolde(source.getSolde() - montant);
        destination.setSolde(destination.getSolde() + montant);

        compteRepository.save(source);
        compteRepository.save(destination);
    }
}
