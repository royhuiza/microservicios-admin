package com.admin.alumno.service;
import com.admin.alumno.entity.Alumno;
import com.admin.alumno.repository.AlumnoRepository;
import org.springframework.stereotype.Service;
import java.util.*;
@Service
public class AlumnoService {
    private final AlumnoRepository repo;
    public AlumnoService(AlumnoRepository repo){
        this.repo=repo;
    }

    public List<Alumno> listar(){
        return repo.findAll();
    }

    public Alumno buscar(Long id){
        return repo.findById(id).orElseThrow(()->new RuntimeException("Alumno no encontrado"));
    }

    public Alumno crear(Alumno a){
        a.setId(null);
        return repo.save(a);
    }

    public Alumno actualizar(Long id,Alumno d){
        Alumno a=buscar(id);
        a.setNombres(d.getNombres());
        a.setApellidos(d.getApellidos());
        a.setEmail(d.getEmail());
        a.setGrado(d.getGrado());
        a.setSeccion(d.getSeccion());
        a.setActivo(d.getActivo());
        return repo.save(a);
    }

    public void eliminar(Long id){
        repo.delete(buscar(id));
    }
}
