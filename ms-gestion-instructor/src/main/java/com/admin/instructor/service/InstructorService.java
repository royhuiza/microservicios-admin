package com.admin.instructor.service;
import com.admin.instructor.entity.Instructor;
import com.admin.instructor.repository.InstructorRepository;
import org.springframework.stereotype.Service;
import java.util.*;
@Service public class InstructorService {
    private final InstructorRepository repo;
    public InstructorService(InstructorRepository repo){
        this.repo=repo;
    }

    public List<Instructor> listar(){
        return repo.findAll();
    }

    public Instructor buscar(Long id){
        return repo.findById(id).orElseThrow(()->new RuntimeException("Instructor no encontrado"));
    }

    public Instructor crear(Instructor i){
        i.setId(null); return repo.save(i);
    }

    public Instructor actualizar(Long id, Instructor d){
        Instructor i=buscar(id);
        i.setNombres(d.getNombres());
        i.setApellidos(d.getApellidos());
        i.setEmail(d.getEmail());
        i.setTelefono(d.getTelefono());
        i.setEspecialidad(d.getEspecialidad());
        i.setActivo(d.getActivo());
        return repo.save(i);
    }

    public void eliminar(Long id){
        repo.delete(buscar(id));
    }
}
