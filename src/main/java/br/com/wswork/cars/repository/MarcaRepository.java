package br.com.wswork.cars.repository;

import br.com.wswork.cars.model.Marca;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MarcaRepository extends JpaRepository<Marca, Long> {
    boolean existsByNomeMarcaIgnoreCase(String nomeMarca);
}
