package com.admin.alumno.controller;
import com.admin.alumno.entity.Alumno;
import com.admin.alumno.service.AlumnoService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController
@RequestMapping("/api/alumnos")
public class AlumnoController {
    private final AlumnoService service;
    public AlumnoController(AlumnoService service){
        this.service=service;
    }

    @GetMapping
    public List<Alumno> listar(){
        return service.listar();
    }

    @GetMapping("/{id}")
    public Alumno buscar(@PathVariable Long id){
        return service.buscar(id);
    }

    @PostMapping
    public Alumno crear(@Valid @RequestBody Alumno a){
        return service.crear(a);
    }

    @PutMapping("/{id}")
    public Alumno actualizar(@PathVariable Long id,@Valid @RequestBody Alumno a){
        return service.actualizar(id,a);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        service.eliminar(id);
    }
}
