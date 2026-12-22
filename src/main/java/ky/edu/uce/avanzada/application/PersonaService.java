package ky.edu.uce.avanzada.application;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import ky.edu.uce.avanzada.domain.model.Persona;
import ky.edu.uce.avanzada.domain.repository.PersonaRepository;

@ApplicationScoped
public class PersonaService {

    
    @Inject
    private PersonaRepository pers;

    
    public Persona buscarporId(Integer id){

        return this.pers.buscarporId(id);
    }

    public void eliminar(Integer id){

        this.pers.eliminar(id);

    }

    public void actualizar(Persona persona){
        this.pers.actualizar(persona);

    }

    public void crear(Persona persona){
        this.pers.crear(persona);
    }

}
