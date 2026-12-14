package br.com.fredericoaraujo.desafio03.uc.client.resource;

import br.com.fredericoaraujo.desafio03.uc.client.dto.ClientRequest;
import br.com.fredericoaraujo.desafio03.uc.client.dto.ClientResponse;
import br.com.fredericoaraujo.desafio03.uc.client.service.ClientService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping(value = "/clients")
public class ClientResource {

    private final ClientService service;

    public ClientResource(ClientService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ClientResponse> store(
            @RequestBody @Valid ClientRequest request) {
        ClientResponse clientResponse = service.store(request);
        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequestUri()
                .path("/{id}")
                .buildAndExpand(clientResponse.id())
                .toUri();
        return ResponseEntity.created(uri).body(clientResponse);
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<ClientResponse> update(
            @PathVariable Long id,
            @RequestBody @Valid ClientRequest request) {
        ClientResponse clientResponse = service.update(id, request);
        return ResponseEntity.ok(clientResponse);
    }

    @GetMapping
    public ResponseEntity<Page<ClientResponse>> findAll(Pageable pageable) {
        Page<ClientResponse> all = service.findAll(pageable);
        return ResponseEntity.ok(all);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<ClientResponse> getClient(@PathVariable Long id) {
        ClientResponse client = service.getClient(id);
        return ResponseEntity.ok(client);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
