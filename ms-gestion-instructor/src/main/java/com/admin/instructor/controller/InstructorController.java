package com.admin.instructor.controller;
import com.admin.instructor.entity.Instructor; import com.admin.instructor.service.InstructorService; import jakarta.validation.Valid; import org.springframework.web.bind.annotation.*; import java.util.*;
@RestController @RequestMapping("/api/instructores")
public class InstructorController {
    private final InstructorService service;
    public InstructorController(InstructorService service){
        this.service=service;
    }
    @GetMapping
    public List<Instructor> listar(){
        return service.listar();
    }
    @GetMapping("/{id}")
    public Instructor buscar(@PathVariable Long id){
        return service.buscar(id);
    }
    @PostMapping
    public Instructor crear(@Valid @RequestBody Instructor i){
        return service.crear(i);
    }
    @PutMapping("/{id}")
    public Instructor actualizar(@PathVariable Long id,@Valid @RequestBody Instructor i){
        return service.actualizar(id,i);
    }
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        service.eliminar(id);
    }
}
