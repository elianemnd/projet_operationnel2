package com.example.demo.Controller;


import com.example.demo.DTO.CreateClientDTO;
import com.example.demo.Entity.Client;
import com.example.demo.Services.ClientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/v1/clients")
@RequiredArgsConstructor
public class ClientController {

    private final ClientService clientService;

    @PostMapping
    //POST /api/v1/clients
    public Client createClient(@RequestBody @Valid CreateClientDTO clientDTO)
    {
        return clientService.addClient(clientDTO);
    }
    //GET /api/v1/clients/3
    @GetMapping
    public List<Client> listClients() {
        return clientService.listClients();
    }

    @GetMapping("/{id}")
    public Client findById(@PathVariable Long id){
        return clientService.findById(id);
    }
    @PutMapping("/{id}")
    public Client updateClient(
            @PathVariable Long id,
            @RequestBody @Valid CreateClientDTO clientDTO) {
        return clientService.updateClient(id, clientDTO);
    }
    @DeleteMapping("/{id}")
    public void deleteClient(@PathVariable Long id){
        clientService.deleteClient(id);
    }

}


