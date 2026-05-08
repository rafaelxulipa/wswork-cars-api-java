package br.com.wswork.cars.repository;

import br.com.wswork.cars.model.Carro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CarroRepository extends JpaRepository<Carro, Long> {

    @Query("SELECT c FROM Carro c JOIN FETCH c.modelo m JOIN FETCH m.marca")
    List<Carro> findAllWithModeloAndMarca();

    List<Carro> findByModeloId(Long modeloId);

    List<Carro> findByModeloMarcaId(Long marcaId);
}
