package ky.edu.uce.avanzada.application;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import ky.edu.uce.avanzada.domain.model.Pasaporte;
import ky.edu.uce.avanzada.domain.repository.PasaporteRepository;

@ApplicationScoped
public class PasaporteService {

    @Inject
    private PasaporteRepository pasa;

    
    public Pasaporte buscarporId(Integer id){

        return this.pasa.buscarporId(id);
    }

    public void eliminar(Integer id){

        this.pasa.eliminar(id);

    }

    public void actualizar(Pasaporte pasaporte){
        this.pasa.actualizar(pasaporte);

    }

    public void crear(Pasaporte pasaporte){
        this.pasa.crear(pasaporte);
    }

}
