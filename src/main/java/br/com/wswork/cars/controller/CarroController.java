package br.com.wswork.cars.controller;

import br.com.wswork.cars.dto.CarroListagemResponse;
import br.com.wswork.cars.dto.CarroRequest;
import br.com.wswork.cars.dto.CarroResponse;
import br.com.wswork.cars.service.CarroService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
public class CarroController {

    private final CarroService service;

    /**
     * Item 2 do teste: endpoint no formato compatível com cars.json,
     * pronto para ser consumido pelo frontend React.
     */
    @GetMapping("/api/cars")
    public Map<String, List<CarroListagemResponse>> listarParaFrontend() {
        return Map.of("cars", service.listarParaFrontend());
    }

    @GetMapping("/api/carros")
    public List<CarroResponse> listar() {
        return service.listarTodos();
    }

    @GetMapping("/api/carros/{id}")
    public CarroResponse buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping("/api/carros")
    @ResponseStatus(HttpStatus.CREATED)
    public CarroResponse criar(@Valid @RequestBody CarroRequest request) {
        return service.criar(request);
    }

    @PutMapping("/api/carros/{id}")
    public CarroResponse atualizar(@PathVariable Long id, @Valid @RequestBody CarroRequest request) {
        return service.atualizar(id, request);
    }

    @DeleteMapping("/api/carros/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}
