package com.admin.instructor.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
@Entity
public class Instructor {
   @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
   @NotBlank
   private String nombres;
   @NotBlank
   private String apellidos;
   @Email @Column(unique=true)
   private String email;
   private String telefono;
   private String especialidad;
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
   public String getTelefono(){
    return telefono;
   }
   public void setTelefono(String telefono){
    this.telefono=telefono;
   }
   public String getEspecialidad(){
    return especialidad;
   }
   public void setEspecialidad(String especialidad){
    this.especialidad=especialidad;
   }
   public Boolean getActivo(){
    return activo;
   }
   public void setActivo(Boolean activo){
    this.activo=activo;
   }
}
