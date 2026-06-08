package com.admin.taller.dto;
public record AlumnoDto(
        Long id,
        String nombres,
        String apellidos,
        String email,
        String grado,
        String seccion,
        Boolean activo){

}
