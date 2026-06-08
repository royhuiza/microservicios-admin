package com.admin.alumno.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Alumno {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @NotBlank
    private String nombres;
    @NotBlank
    private String apellidos;
    @Email
    @Column(unique=true)
    private String email;
    private String grado;
    private String seccion;
    private Boolean activo=true;
    public Long getId(){
        return id;
    }
    public void setId(Long id){
        this.id=id;
    }

    public String getNombres(){
        return nombres;
    }

    public void setNombres(String nombres){
        this.nombres=nombres;
    }

    public String getApellidos(){
        return apellidos;
    }

    public void setApellidos(String apellidos){
        this.apellidos=apellidos;
    }

    public String getEmail(){
        return email;
    }

    public void setEmail(String email){
        this.email=email;
    }

    public String getGrado(){
        return grado;
    }

    public void setGrado(String grado){
        this.grado=grado;
    }

    public String getSeccion(){
        return seccion;
    }

    public void setSeccion(String seccion){
        this.seccion=seccion;
    }

    public Boolean getActivo(){
        return activo;
    }

    public void setActivo(Boolean activo){
        this.activo=activo;
    }
}
