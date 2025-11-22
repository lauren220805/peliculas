package ucun.gestiondepeliculas.model;

import jakarta.persistence.*;

@Entity
public class Actor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idActor;
    private String nombre;
    private String nacionalidad;
    public Integer getIdActor(){return idActor;}
    public void setIdActor(Integer idActor){this.idActor=idActor;}
    public String getNombre(){return nombre;}
    public void setNombre(String nombre){this.nombre=nombre;}
    public String getNacionalidad(){return nacionalidad;}
    public void setNacionalidad(String nacionalidad){this.nacionalidad=nacionalidad;}
}
