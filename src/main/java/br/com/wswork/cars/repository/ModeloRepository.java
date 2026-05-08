package br.com.wswork.cars.repository;

import br.com.wswork.cars.model.Modelo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ModeloRepository extends JpaRepository<Modelo, Long> {

    List<Modelo> findByMarcaId(Long marcaId);

    @Query("SELECT m FROM Modelo m JOIN FETCH m.marca")
    List<Modelo> findAllWithMarca();
}
