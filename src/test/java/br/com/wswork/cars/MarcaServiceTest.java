package br.com.wswork.cars;

import br.com.wswork.cars.dto.MarcaRequest;
import br.com.wswork.cars.exception.ResourceNotFoundException;
import br.com.wswork.cars.model.Marca;
import br.com.wswork.cars.repository.MarcaRepository;
import br.com.wswork.cars.service.MarcaService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MarcaServiceTest {

    @Mock MarcaRepository repository;
    @InjectMocks MarcaService service;

    @Test
    void listarTodas_retornaListaMapeada() {
        when(repository.findAll()).thenReturn(List.of(
                Marca.builder().id(1L).nomeMarca("Toyota").build()
        ));
        var result = service.listarTodas();
        assertThat(result).hasSize(1);
        assertThat(result.get(0).nomeMarca()).isEqualTo("Toyota");
    }

    @Test
    void buscarPorId_lancaExcecaoSeNaoEncontrado() {
        when(repository.findById(99L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> service.buscarPorId(99L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("99");
    }

    @Test
    void criar_lancaExcecaoSeMarcaDuplicada() {
        when(repository.existsByNomeMarcaIgnoreCase("Toyota")).thenReturn(true);
        assertThatThrownBy(() -> service.criar(new MarcaRequest("Toyota")))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void criar_salvaMarcaNova() {
        when(repository.existsByNomeMarcaIgnoreCase("Honda")).thenReturn(false);
        var saved = Marca.builder().id(10L).nomeMarca("Honda").build();
        when(repository.save(any())).thenReturn(saved);
        var result = service.criar(new MarcaRequest("Honda"));
        assertThat(result.id()).isEqualTo(10L);
        assertThat(result.nomeMarca()).isEqualTo("Honda");
    }
}
