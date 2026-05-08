package br.com.wswork.cars.dto;

import jakarta.validation.constraints.*;

public record CarroRequest(
        @NotNull(message = "ID do modelo é obrigatório")
        Long modeloId,

        @NotNull @Min(1900)
        Integer ano,

        @NotBlank(message = "Combustível é obrigatório")
        String combustivel,

        @NotNull @Min(2) @Max(4)
        Integer numPortas,

        @NotBlank(message = "Cor é obrigatória")
        String cor
) {}
