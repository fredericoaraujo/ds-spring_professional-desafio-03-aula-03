package br.com.fredericoaraujo.desafio03.uc.client.service;

import br.com.fredericoaraujo.desafio03.entities.Client;
import br.com.fredericoaraujo.desafio03.infra.exceptions.NotFoundException;
import br.com.fredericoaraujo.desafio03.uc.client.dto.ClientRequest;
import br.com.fredericoaraujo.desafio03.uc.client.dto.ClientResponse;
import br.com.fredericoaraujo.desafio03.uc.client.repository.ClientRepository;
import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ClientService {

    private final ClientRepository repository;

    public ClientService(ClientRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public Page<ClientResponse> findAll(Pageable pageable) {
        Page<Client> list = repository.findAll(pageable);
        return list.map(this::toResponse);
    }

    @Transactional(readOnly = true)
    public ClientResponse getClient(Long id) {
        return toResponse(findEntityById(id));
    }

    @Transactional
    public ClientResponse store(ClientRequest request) {
        Client entity = updateEntity(request);
        return toResponse(repository.save(entity));
    }

    @Transactional
    public ClientResponse update(Long id, ClientRequest request) {
        Client client = findEntityById(id);

        var entity = updateEntity(client, request);

        return toResponse(repository.save(entity));
    }

    @Transactional
    public void delete(Long id) {
        Client client = findEntityById(id);
        repository.delete(client);
    }

    private @NonNull Client findEntityById(Long id) {
        return repository
                .findById(id)
                .orElseThrow(() -> new NotFoundException(String.format("Client {%d} not found", id)));
    }

    private ClientResponse toResponse(Client client) {
        return new ClientResponse(
                client.getId(),
                client.getName(),
                client.getCpf(),
                client.getIncome(),
                client.getBirthDate(),
                client.getChildren());
    }

    private Client updateEntity(ClientRequest request) {
        return new Client(
                request.name(),
                request.cpf(),
                request.income(),
                request.birthDate(),
                request.children());
    }

    private Client updateEntity(Client client, ClientRequest request) {
        client.setName(request.name());
        client.setBirthDate(request.birthDate());
        client.setChildren(request.children());
        client.setCpf(request.cpf());
        client.setIncome(request.income());
        return client;
    }


}
