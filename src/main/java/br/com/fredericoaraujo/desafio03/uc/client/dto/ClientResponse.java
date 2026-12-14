package br.com.fredericoaraujo.desafio03.uc.client.dto;

import java.time.LocalDate;

public record ClientResponse(
        Long id,
        String name,
        String cpf,
        Double income,
        LocalDate birthDate,
        Integer children) {
}
