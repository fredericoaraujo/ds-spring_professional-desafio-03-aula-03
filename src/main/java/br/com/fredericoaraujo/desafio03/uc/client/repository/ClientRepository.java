package br.com.fredericoaraujo.desafio03.uc.client.repository;

import br.com.fredericoaraujo.desafio03.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
}
