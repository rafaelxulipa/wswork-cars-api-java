package br.com.wswork.cars.service;

import br.com.wswork.cars.dto.CarroListagemResponse;
import br.com.wswork.cars.dto.CarroRequest;
import br.com.wswork.cars.dto.CarroResponse;
import br.com.wswork.cars.exception.ResourceNotFoundException;
import br.com.wswork.cars.model.Carro;
import br.com.wswork.cars.model.Modelo;
import br.com.wswork.cars.repository.CarroRepository;
import br.com.wswork.cars.repository.ModeloRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CarroService {

    private final CarroRepository carroRepository;
    private final ModeloRepository modeloRepository;

    /** Listagem no formato do item 2 — compatível com cars.json */
    public List<CarroListagemResponse> listarParaFrontend() {
        return carroRepository.findAllWithModeloAndMarca()
                .stream()
                .map(CarroListagemResponse::from)
                .toList();
    }

    public List<CarroResponse> listarTodos() {
        return carroRepository.findAllWithModeloAndMarca()
                .stream()
                .map(CarroResponse::from)
                .toList();
    }

    public CarroResponse buscarPorId(Long id) {
        return CarroResponse.from(findOrThrow(id));
    }

    @Transactional
    public CarroResponse criar(CarroRequest request) {
        Modelo modelo = modeloRepository.findById(request.modeloId())
                .orElseThrow(() -> new ResourceNotFoundException("Modelo", request.modeloId()));
        Carro carro = Carro.builder()
                .modelo(modelo)
                .timestampCadastro(Instant.now().getEpochSecond())
                .ano(request.ano())
                .combustivel(request.combustivel().toUpperCase())
                .numPortas(request.numPortas())
                .cor(request.cor().toUpperCase())
                .build();
        return CarroResponse.from(carroRepository.save(carro));
    }

    @Transactional
    public CarroResponse atualizar(Long id, CarroRequest request) {
        Carro carro = findOrThrow(id);
        Modelo modelo = modeloRepository.findById(request.modeloId())
                .orElseThrow(() -> new ResourceNotFoundException("Modelo", request.modeloId()));
        carro.setModelo(modelo);
        carro.setAno(request.ano());
        carro.setCombustivel(request.combustivel().toUpperCase());
        carro.setNumPortas(request.numPortas());
        carro.setCor(request.cor().toUpperCase());
        return CarroResponse.from(carroRepository.save(carro));
    }

    @Transactional
    public void deletar(Long id) {
        findOrThrow(id);
        carroRepository.deleteById(id);
    }

    private Carro findOrThrow(Long id) {
        return carroRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Carro", id));
    }
}
