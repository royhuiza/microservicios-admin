package com.admin.taller.controller;
import com.admin.taller.dto.TallerDetalleDto;
import com.admin.taller.entity.Taller;
import com.admin.taller.service.TallerService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController
@RequestMapping("/api/talleres")
public class TallerController {
    private final TallerService service;
    public TallerController(TallerService service){
        this.service=service;
    }
    @GetMapping
    public List<Taller> listar(){
        return service.listar();
    }
    @GetMapping("/{id}")
    public Taller buscar(@PathVariable Long id){
        return service.buscar(id);
    }
    @GetMapping("/{id}/detalle")
    public TallerDetalleDto detalle(@PathVariable Long id){
        return service.detalle(id);
    }
    @PostMapping
    public Taller crear(@Valid @RequestBody Taller t){
        return service.crear(t);
    }
    @PutMapping("/{id}")
    public Taller actualizar(@PathVariable Long id,@Valid @RequestBody Taller t){
        return service.actualizar(id,t);
    }
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        service.eliminar(id);
    }
}
