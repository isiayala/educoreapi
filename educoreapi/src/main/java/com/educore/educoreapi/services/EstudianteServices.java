package com.educore.educoreapi.services;

import com.educore.educoreapi.model.Estudiante;
import com.educore.educoreapi.repository.EstudianteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EstudianteServices {

    private final EstudianteRepository estudianteRepository;

    public EstudianteServices(EstudianteRepository estudianteRepository) {
        this.estudianteRepository = estudianteRepository;
    }

    //Listar todos los estudiantes

    public List<Estudiante> listarTodos(){
        return estudianteRepository.findAll();
    }

    //Buscar por id

    public Optional<Estudiante> buscarPorId(Integer id){
        return estudianteRepository.findById(id);
    }

    //Eliminar por id
    public boolean eliminarEstudiantePorId(Integer id){
        if (estudianteRepository.existsById(id)){
            estudianteRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
