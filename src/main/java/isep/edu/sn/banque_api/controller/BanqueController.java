package isep.edu.sn.banque_api.controller;

import isep.edu.sn.banque_api.entity.Client;
import isep.edu.sn.banque_api.entity.Compte;
import isep.edu.sn.banque_api.service.BanqueService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class BanqueController {

    private final BanqueService banqueService;

    @GetMapping("/client")
    public ResponseEntity<List<Client>> getClients() {
        return ResponseEntity.ok(banqueService.getAllClients());
    }

    @GetMapping("/solde/{rib}")
    public ResponseEntity<Compte> getSolde(@PathVariable String rib) {
        return ResponseEntity.ok(banqueService.getSolde(rib));
    }

    @PostMapping("/create")
    public ResponseEntity<Compte> create(@RequestBody Compte compte) {
        return ResponseEntity.status(HttpStatus.CREATED).body(banqueService.createCompte(compte));
    }

    @PostMapping("/transfert")
    public ResponseEntity<String> transfert(@RequestBody Map<String, Object> req) {
        banqueService.transfert(
                (String) req.get("ribSource"),
                (String) req.get("ribDestination"),
                Double.parseDouble(req.get("montant").toString())
        );
        return ResponseEntity.ok("Transfert effectué avec succès");
    }
}
