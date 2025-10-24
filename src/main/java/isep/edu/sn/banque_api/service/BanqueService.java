package isep.edu.sn.banque_api.service;

import isep.edu.sn.banque_api.entity.Client;
import isep.edu.sn.banque_api.entity.Compte;
import java.util.List;

public interface BanqueService {

    // Liste de tous les clients
    List<Client> getAllClients();

    // Solde d’un compte
    Compte getSolde(String rib);

    // Créer un compte
    Compte createCompte(Compte compte);

    // Faire un transfert
    void transfert(String ribSource, String ribDestination, double montant);
}
