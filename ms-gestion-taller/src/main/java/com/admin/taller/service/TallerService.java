package com.admin.taller.service;
import com.admin.taller.client.*;
import com.admin.taller.dto.*;
import com.admin.taller.entity.Taller;
import com.admin.taller.repository.TallerRepository;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class TallerService {
    private final TallerRepository repo;
    private final InstructorClient instructorClient;
    private final AlumnoClient alumnoClient;
    public TallerService(TallerRepository repo, InstructorClient instructorClient, AlumnoClient alumnoClient){
        this.repo=repo;
        this.instructorClient=instructorClient;
        this.alumnoClient=alumnoClient;
    }
    public List<Taller> listar(){
        return repo.findAll();
    }
    public Taller buscar(Long id){
        return repo.findById(id).orElseThrow(()->new RuntimeException("Taller no encontrado"));
    }
    public TallerDetalleDto detalle(Long id){
        Taller t=buscar(id);
        InstructorDto i=t.getInstructorId()==null?null:instructorClient.buscar(t.getInstructorId());
        AlumnoDto a=t.getAlumnoId()==null?null:alumnoClient.buscar(t.getAlumnoId());
        return new TallerDetalleDto(t,i,a);
    }
    public Taller crear(Taller t){
        t.setId(null);
        return repo.save(t);
    }
    public Taller actualizar(Long id,Taller d){
        Taller t=buscar(id);
        t.setNombre(d.getNombre());
        t.setDescripcion(d.getDescripcion());
        t.setFechaInicio(d.getFechaInicio());
        t.setFechaFin(d.getFechaFin());
        t.setInstructorId(d.getInstructorId());
        t.setAlumnoId(d.getAlumnoId());
        t.setActivo(d.getActivo());
        return repo.save(t);
    }
    public void eliminar(Long id){
        repo.delete(buscar(id));
    }
}
