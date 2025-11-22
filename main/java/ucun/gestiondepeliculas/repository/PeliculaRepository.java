package ucun.gestiondepeliculas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ucun.gestiondepeliculas.model.*;

public interface PeliculaRepository extends JpaRepository<Pelicula, Integer>{}
