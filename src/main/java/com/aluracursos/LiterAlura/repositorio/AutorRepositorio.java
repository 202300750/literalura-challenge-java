package com.aluracursos.LiterAlura.repositorio;

import com.aluracursos.LiterAlura.modelo.Autor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AutorRepositorio extends JpaRepository<Autor, Long> {

    // Buscar un autor por nombre (ignorando mayúsculas/minúsculas)
    Optional<Autor> findByNameIgnoreCase(String name);

    // Autores vivos en un año (nacieron antes o en 'anio' y fallecieron después o en 'anio')
    List<Autor> findByAnioNacimientoLessThanEqualAndAnioFallecimientoGreaterThanEqual(
            Integer anioNacimiento,
            Integer anioFallecimiento
    );

    // Autores nacidos antes o en 'anio' que aún no tienen fecha de fallecimiento
    List<Autor> findByAnioNacimientoLessThanEqualAndAnioFallecimientoIsNull(
            Integer anio
    );
}
