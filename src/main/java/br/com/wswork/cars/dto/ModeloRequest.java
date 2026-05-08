package br.com.wswork.cars.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record ModeloRequest(
        @NotNull(message = "ID da marca é obrigatório")
        Long marcaId,

        @NotBlank(message = "Nome do modelo é obrigatório")
        String nome,

        @NotNull @PositiveOrZero
        BigDecimal valorFipe
) {}
