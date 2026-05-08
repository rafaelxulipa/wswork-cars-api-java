package br.com.wswork.cars.service;

import br.com.wswork.cars.dto.MarcaRequest;
import br.com.wswork.cars.dto.MarcaResponse;
import br.com.wswork.cars.exception.ResourceNotFoundException;
import br.com.wswork.cars.model.Marca;
import br.com.wswork.cars.repository.MarcaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MarcaService {

    private final MarcaRepository repository;

    public List<MarcaResponse> listarTodas() {
        return repository.findAll().stream().map(MarcaResponse::from).toList();
    }

    public MarcaResponse buscarPorId(Long id) {
        return MarcaResponse.from(findOrThrow(id));
    }

    @Transactional
    public MarcaResponse criar(MarcaRequest request) {
        if (repository.existsByNomeMarcaIgnoreCase(request.nomeMarca())) {
            throw new IllegalArgumentException("Já existe uma marca com o nome: " + request.nomeMarca());
        }
        Marca marca = Marca.builder().nomeMarca(request.nomeMarca()).build();
        return MarcaResponse.from(repository.save(marca));
    }

    @Transactional
    public MarcaResponse atualizar(Long id, MarcaRequest request) {
        Marca marca = findOrThrow(id);
        marca.setNomeMarca(request.nomeMarca());
        return MarcaResponse.from(repository.save(marca));
    }

    @Transactional
    public void deletar(Long id) {
        findOrThrow(id);
        repository.deleteById(id);
    }

    private Marca findOrThrow(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Marca", id));
    }
}
