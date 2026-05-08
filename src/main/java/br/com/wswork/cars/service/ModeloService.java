package br.com.wswork.cars.service;

import br.com.wswork.cars.dto.ModeloRequest;
import br.com.wswork.cars.dto.ModeloResponse;
import br.com.wswork.cars.exception.ResourceNotFoundException;
import br.com.wswork.cars.model.Marca;
import br.com.wswork.cars.model.Modelo;
import br.com.wswork.cars.repository.MarcaRepository;
import br.com.wswork.cars.repository.ModeloRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ModeloService {

    private final ModeloRepository modeloRepository;
    private final MarcaRepository marcaRepository;

    public List<ModeloResponse> listarTodos() {
        return modeloRepository.findAllWithMarca().stream().map(ModeloResponse::from).toList();
    }

    public ModeloResponse buscarPorId(Long id) {
        return ModeloResponse.from(findOrThrow(id));
    }

    @Transactional
    public ModeloResponse criar(ModeloRequest request) {
        Marca marca = marcaRepository.findById(request.marcaId())
                .orElseThrow(() -> new ResourceNotFoundException("Marca", request.marcaId()));
        Modelo modelo = Modelo.builder()
                .marca(marca)
                .nome(request.nome())
                .valorFipe(request.valorFipe())
                .build();
        return ModeloResponse.from(modeloRepository.save(modelo));
    }

    @Transactional
    public ModeloResponse atualizar(Long id, ModeloRequest request) {
        Modelo modelo = findOrThrow(id);
        Marca marca = marcaRepository.findById(request.marcaId())
                .orElseThrow(() -> new ResourceNotFoundException("Marca", request.marcaId()));
        modelo.setMarca(marca);
        modelo.setNome(request.nome());
        modelo.setValorFipe(request.valorFipe());
        return ModeloResponse.from(modeloRepository.save(modelo));
    }

    @Transactional
    public void deletar(Long id) {
        findOrThrow(id);
        modeloRepository.deleteById(id);
    }

    private Modelo findOrThrow(Long id) {
        return modeloRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Modelo", id));
    }
}
