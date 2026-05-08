package br.com.wswork.cars.controller;

import br.com.wswork.cars.dto.ModeloRequest;
import br.com.wswork.cars.dto.ModeloResponse;
import br.com.wswork.cars.service.ModeloService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/modelos")
@RequiredArgsConstructor
public class ModeloController {

    private final ModeloService service;

    @GetMapping
    public List<ModeloResponse> listar() {
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public ModeloResponse buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ModeloResponse criar(@Valid @RequestBody ModeloRequest request) {
        return service.criar(request);
    }

    @PutMapping("/{id}")
    public ModeloResponse atualizar(@PathVariable Long id, @Valid @RequestBody ModeloRequest request) {
        return service.atualizar(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}
