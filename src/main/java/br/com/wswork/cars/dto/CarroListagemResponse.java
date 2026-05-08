package br.com.wswork.cars.dto;

import br.com.wswork.cars.model.Carro;

import java.math.BigDecimal;

/**
 * DTO no formato exato exigido pelo item 2 do teste,
 * compatível com o JSON em https://wswork.com.br/cars.json
 */
public record CarroListagemResponse(
        Long id,
        Long timestampCadastro,
        Long modeloId,
        Integer ano,
        String combustivel,
        Integer numPortas,
        String cor,
        String nomeModelo,
        BigDecimal valor,
        Long brand
) {
    public static CarroListagemResponse from(Carro c) {
        return new CarroListagemResponse(
                c.getId(),
                c.getTimestampCadastro(),
                c.getModelo().getId(),
                c.getAno(),
                c.getCombustivel(),
                c.getNumPortas(),
                c.getCor(),
                c.getModelo().getNome(),
                c.getModelo().getValorFipe(),
                c.getModelo().getMarca().getId()
        );
    }
}
