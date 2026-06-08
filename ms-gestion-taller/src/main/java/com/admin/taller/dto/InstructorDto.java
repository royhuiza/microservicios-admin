package com.admin.taller.dto;
public record InstructorDto(
        Long id,
        String nombres,
        String apellidos,
        String email,
        String telefono,
        String especialidad,
        Boolean activo){

}
