package com.admin.taller.client;

import com.admin.taller.dto.AlumnoDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ms-gestion-alumno")
public interface AlumnoClient {

    @GetMapping("/api/alumnos/{id}")
    AlumnoDto buscar(@PathVariable("id") Long id);
}