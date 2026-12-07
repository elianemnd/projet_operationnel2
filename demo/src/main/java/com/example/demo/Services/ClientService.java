package com.example.demo.Services;

import com.example.demo.DTO.CreateClientDTO;
import com.example.demo.Entity.Client;
import com.example.demo.Repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class ClientService {

    private final ClientRepository clientRepository;

    public Client addClient(CreateClientDTO clientDTO)
    {
        Client client = new Client();
        client.setEmail(clientDTO.email());
        client.setFirstname(clientDTO.firstname());
        client.setLastname(clientDTO.lastname());
        return clientRepository.save(client);
    }

    public List<Client> listClients()
    {
        return clientRepository.findAll();
    }


    public Client findById(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client introuvable"));
    }
    public Client updateClient(Long id, CreateClientDTO clientDTO){
        Client existingClient = findById(id);
        existingClient.setFirstname(clientDTO.firstname());
        existingClient.setLastname(clientDTO.lastname());
        existingClient.setEmail(clientDTO.email());

        return clientRepository.save(existingClient);

}
    public void  deleteClient(Long id){
        Client client = findById(id);
        clientRepository.delete(client);
    }


}

