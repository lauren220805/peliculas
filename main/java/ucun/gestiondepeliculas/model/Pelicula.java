package ucun.gestiondepeliculas.model;

import jakarta.persistence.*;
import java.util.*;

@Entity
public class Pelicula {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idPelicula;
    private String titulo;
    private Integer añoEstreno;
    private String sinopsis;

    @ManyToOne
    @JoinColumn(name="id_genero")
    private Genero genero;

    @ManyToMany
    @JoinTable(name="pelicula_actor",
        joinColumns=@JoinColumn(name="id_pelicula"),
        inverseJoinColumns=@JoinColumn(name="id_actor"))
    private List<Actor> actores = new ArrayList<>();

    public Integer getIdPelicula(){return idPelicula;}
    public void setIdPelicula(Integer idPelicula){this.idPelicula=idPelicula;}
    public String getTitulo(){return titulo;}
    public void setTitulo(String titulo){this.titulo=titulo;}
    public Integer getAñoEstreno(){return añoEstreno;}
    public void setAñoEstreno(Integer añoEstreno){this.añoEstreno=añoEstreno;}
    public String getSinopsis(){return sinopsis;}
    public void setSinopsis(String sinopsis){this.sinopsis=sinopsis;}
    public Genero getGenero(){return genero;}
    public void setGenero(Genero genero){this.genero=genero;}
    public List<Actor> getActores(){return actores;}
    public void setActores(List<Actor> actores){this.actores=actores;}
}
