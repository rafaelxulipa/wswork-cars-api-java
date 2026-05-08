package br.com.wswork.cars.dto;

import br.com.wswork.cars.model.Carro;

public record CarroResponse(
        Long id,
        Long timestampCadastro,
        Long modeloId,
        String nomeModelo,
        Long marcaId,
        String nomeMarca,
        Integer ano,
        String combustivel,
        Integer numPortas,
        String cor
) {
    public static CarroResponse from(Carro c) {
        return new CarroResponse(
                c.getId(),
                c.getTimestampCadastro(),
                c.getModelo().getId(),
                c.getModelo().getNome(),
                c.getModelo().getMarca().getId(),
                c.getModelo().getMarca().getNomeMarca(),
                c.getAno(),
                c.getCombustivel(),
                c.getNumPortas(),
                c.getCor()
        );
    }
}
