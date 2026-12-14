package br.com.fredericoaraujo.desafio03.uc.client.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;

import java.time.LocalDate;

public record ClientRequest(
        @NotBlank(message = "Campo requerido")
        String name,
        String cpf,
        Double income,
        @PastOrPresent(message = "A data de nascimento não pode ser futura")
        LocalDate birthDate,
        Integer children) {
}
