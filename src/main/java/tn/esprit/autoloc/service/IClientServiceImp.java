
package tn.esprit.autoloc.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.dto.ClientRequestDto;
import tn.esprit.autoloc.dto.ClientResponseDto;
import tn.esprit.autoloc.mapper.ClientMapper;
import tn.esprit.autoloc.repository.ClientRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@AllArgsConstructor
public class IClientServiceImp implements IClientService {

    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;

    // Ajouter un client (ancienne méthode CRUD)
    @Override
    public Client ajouterClient(Client client) {
        return clientRepository.save(client);
    }

    // Modifier un client
    @Override
    public Client modifierClient(Client client) {
        return clientRepository.save(client);
    }

    // Afficher tous les clients
    @Override
    public List<Client> afficherToutesClient() {
        return clientRepository.findAll();
    }

    // Afficher un client par ID
    @Override
    public Client afficherClientById(Long id) {
        return clientRepository.findById(id).orElse(null);
    }

    // Supprimer un client
    @Override
    public void supprimerClient(Long id) {
        clientRepository.deleteById(id);
    }

    // Ajouter un client avec DTO
    @Override
    public ClientResponseDto ajouterClient(ClientRequestDto dto) {
        Client client = clientMapper.toEntity(dto);

        client.setDateInscription(LocalDate.now());

        Client savedClient = clientRepository.save(client);

        return clientMapper.toResponseDto(savedClient);
    }

    // Consulter un client par ID avec DTO
    @Override
    public ClientResponseDto afficherClient(Long id) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client introuvable"));

        return clientMapper.toResponseDto(client);
    }
}
