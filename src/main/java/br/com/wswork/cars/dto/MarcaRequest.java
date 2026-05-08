package br.com.wswork.cars.dto;

import jakarta.validation.constraints.NotBlank;

public record MarcaRequest(
        @NotBlank(message = "Nome da marca é obrigatório")
        String nomeMarca
) {}
