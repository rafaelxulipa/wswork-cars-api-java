package br.com.wswork.cars.dto;

import br.com.wswork.cars.model.Modelo;
import java.math.BigDecimal;

public record ModeloResponse(Long id, Long marcaId, String nomeMarca, String nome, BigDecimal valorFipe) {
    public static ModeloResponse from(Modelo m) {
        return new ModeloResponse(
                m.getId(),
                m.getMarca().getId(),
                m.getMarca().getNomeMarca(),
                m.getNome(),
                m.getValorFipe()
        );
    }
}
