package com.admin.taller.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Entity
public class Taller {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @NotBlank
    private String nombre;
    private String descripcion;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private Long instructorId;
    private Long alumnoId;
    private Boolean activo=true;

    public Long getId(){
        return id;
    }
    public void setId(Long id){
        this.id=id;
    }
    public String getNombre(){
        return nombre;
    }
    public void setNombre(String nombre){
        this.nombre=nombre;
    }
    public String getDescripcion(){
        return descripcion;
    }
    public void setDescripcion(String descripcion){
        this.descripcion=descripcion;
    }
    public LocalDate getFechaInicio(){
        return fechaInicio;
    }
    public void setFechaInicio(LocalDate fechaInicio){
        this.fechaInicio=fechaInicio;
    }
    public LocalDate getFechaFin(){
        return fechaFin;
    }
    public void setFechaFin(LocalDate fechaFin){
        this.fechaFin=fechaFin;
    }
    public Long getInstructorId(){
        return instructorId;
    }
    public void setInstructorId(Long instructorId){
        this.instructorId=instructorId;
    }
    public Long getAlumnoId(){return alumnoId;
    }
    public void setAlumnoId(Long alumnoId){
        this.alumnoId=alumnoId;
    }
    public Boolean getActivo(){
        return activo;
    }
    public void setActivo(Boolean activo){
        this.activo=activo;
    }
}
