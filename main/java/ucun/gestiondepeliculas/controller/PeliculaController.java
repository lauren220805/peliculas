package ucun.gestiondepeliculas.controller;

import ucun.gestiondepeliculas.service.PeliculaService;
import ucun.gestiondepeliculas.model.Pelicula;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/peliculas")
public class PeliculaController {

    @Autowired
    private PeliculaService service;

    @GetMapping
    public List<Pelicula> listar(){return service.listar();}

    @GetMapping("/{id}")
    public Pelicula obtener(@PathVariable Integer id){return service.obtener(id);}

    @PostMapping
    public Pelicula crear(@RequestBody Pelicula p){return service.guardar(p);}

    @PutMapping("/{id}")
    public Pelicula actualizar(@PathVariable Integer id, @RequestBody Pelicula p){
        Pelicula actual = service.obtener(id);
        if(actual==null) return null;
        actual.setTitulo(p.getTitulo());
        actual.setAñoEstreno(p.getAñoEstreno());
        actual.setSinopsis(p.getSinopsis());
        actual.setGenero(p.getGenero());
        return service.guardar(actual);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id){service.eliminar(id);}
}
