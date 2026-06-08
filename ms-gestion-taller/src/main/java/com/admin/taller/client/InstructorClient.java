package com.admin.taller.client;

import com.admin.taller.dto.InstructorDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ms-gestion-instructor")
public interface InstructorClient {

    @GetMapping("/api/instructores/{id}")
    InstructorDto buscar(@PathVariable("id") Long id);
}