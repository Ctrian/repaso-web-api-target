package uce.edu.inscripcion.aplication;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.edu.inscripcion.domain.Estudiante;
import uce.edu.inscripcion.infraestructure.EstudianteRepository;

@Transactional
@ApplicationScoped
public class EstudianteService {

    @Inject
    private EstudianteRepository estudianteRepository;

    public List<Estudiante> findAll() {
        return estudianteRepository.findAll().list();
    }

    public Estudiante save(Estudiante estudiante) {
        estudianteRepository.persist(estudiante);
        return estudiante;
    }
}
