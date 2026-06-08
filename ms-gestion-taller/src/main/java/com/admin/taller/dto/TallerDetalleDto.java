package com.admin.taller.dto;
import com.admin.taller.entity.Taller;
public record TallerDetalleDto(
        Taller taller,
        InstructorDto instructor,
        AlumnoDto alumno){

}
