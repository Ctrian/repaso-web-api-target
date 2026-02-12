package uce.edu.inscripcion.interfaces;

import java.util.List;

import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import uce.edu.inscripcion.aplication.EstudianteService;
import uce.edu.inscripcion.domain.Estudiante;

@Path("/estudiantes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class EstudianteResource {

    @Inject
    private EstudianteService estudianteService;

    @GET
    @Path("/listar")
    // @RolesAllowed("admin")
    public List<Estudiante> findAll() {
        return estudianteService.findAll();
    }

    @POST
    @Path("/guardar")
    public Estudiante save(Estudiante estudiante) {
        return estudianteService.save(estudiante);
    }

}
