package ucun.gestiondepeliculas.service;

import org.springframework.stereotype.Service;
import ucun.gestiondepeliculas.repository.PeliculaRepository;
import ucun.gestiondepeliculas.model.Pelicula;
import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;

@Service
public class PeliculaService {
    @Autowired
    private PeliculaRepository repo;

    public List<Pelicula> listar(){return repo.findAll();}
    public Pelicula obtener(Integer id){return repo.findById(id).orElse(null);}
    public Pelicula guardar(Pelicula p){return repo.save(p);}
    public void eliminar(Integer id){repo.deleteById(id);}
}
