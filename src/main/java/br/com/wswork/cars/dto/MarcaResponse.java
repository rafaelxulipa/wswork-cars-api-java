package br.com.wswork.cars.dto;

import br.com.wswork.cars.model.Marca;

public record MarcaResponse(Long id, String nomeMarca) {
    public static MarcaResponse from(Marca m) {
        return new MarcaResponse(m.getId(), m.getNomeMarca());
    }
}
