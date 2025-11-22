package ucun.gestiondepeliculas.model;

import jakarta.persistence.*;

@Entity
public class Genero {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idGenero;
    private String descripcion;
    public Integer getIdGenero(){return idGenero;}
    public void setIdGenero(Integer idGenero){this.idGenero=idGenero;}
    public String getDescripcion(){return descripcion;}
    public void setDescripcion(String descripcion){this.descripcion=descripcion;}
}
