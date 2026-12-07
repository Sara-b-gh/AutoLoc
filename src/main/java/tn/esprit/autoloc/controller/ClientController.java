
package tn.esprit.autoloc.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.dto.ClientRequestDto;
import tn.esprit.autoloc.dto.ClientResponseDto;
import tn.esprit.autoloc.service.IClientService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/clients")
@Tag(name = "gestion de clients", description = "CRUD")
public class ClientController {

    private final IClientService clientService;

    // Ajouter un client avec DTO
    @Operation(summary = "Ajouter un client")
    @PostMapping("/ajouterClient")
    public ClientResponseDto ajouterClient(
            @Valid @RequestBody ClientRequestDto dto) {
        return clientService.ajouterClient(dto);
    }

    // Modifier un client
    @Operation(summary = "Modifier un client")
    @PutMapping("/modifierClient")
    public Client modifierClient(@RequestBody Client client) {
        return clientService.modifierClient(client);
    }

    // Supprimer un client
    @Operation(summary = "Supprimer un client")
    @DeleteMapping("/supprimerClient/{idClient}")
    public void supprimerClient(@PathVariable Long idClient) {
        clientService.supprimerClient(idClient);
    }

    // Afficher tous les clients
    @Operation(summary = "Afficher tous les clients")
    @GetMapping("/afficherToutesClients")
    public List<Client> getAllClients() {
        return clientService.afficherToutesClient();
    }

    // Consulter un client par ID avec DTO
    @Operation(summary = "Consulter un client par ID")
    @GetMapping("/afficherClientById/{id}")
    public ClientResponseDto getClientById(@PathVariable Long id) {
        return clientService.afficherClient(id);
    }
}
