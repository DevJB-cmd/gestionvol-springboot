package com.gestionvol.demo.ServicesImp;

import com.gestionvol.demo.Services.ClientService;
import com.gestionvol.demo.entity.Client;
import com.gestionvol.demo.repository.ClientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClientServiceImp implements ClientService {

    private final ClientRepository clientRepository;

    public ClientServiceImp(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    @Override
    public Client save(Client client) {
        return clientRepository.save(client);
    }

    @Override
    public Client update(Client client, long id) {

        Client clientFind = clientRepository.findById(id).orElse(null);
        clientFind.setNom(client.getNom());
        clientFind.setPrenom(client.getPrenom());
        clientFind.setSexe(client.getSexe());
        clientFind.setAdresse(client.getAdresse());
        clientFind.setTelephone(client.getTelephone());
        clientFind.setEmail(client.getEmail());
        clientFind.setNumero(client.getNumero());
        clientFind.setDateInscription(client.getDateInscription());

        Client update = clientRepository.save(clientFind);
        return update;
    }

    @Override
    public List<Client> findAll() {
        return clientRepository.findAll();
    }

    @Override
    public void delete(long id) {
        Client clientFind = clientRepository.findById(id).orElse(null);
        clientRepository.deleteById(clientFind.getId());
    }

    @Override
    public Client findById(long id) {
        Client clientFind = clientRepository.findById(id).orElse(null);
        return clientFind;
    }
}
