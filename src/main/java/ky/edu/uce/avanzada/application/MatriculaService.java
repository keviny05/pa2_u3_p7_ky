package ky.edu.uce.avanzada.application;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import ky.edu.uce.avanzada.domain.model.Matricula;
import ky.edu.uce.avanzada.domain.repository.MatriculaRepository;

@ApplicationScoped
public class MatriculaService {

    @Inject
    private MatriculaRepository matr;

    public Matricula buscarporId(Integer id) {
        return this.matr.buscarporId(id);
    }

    public void eliminar(Integer id) {
        this.matr.eliminar(id);
    }

    public void actualizar(Matricula matricula) {
        this.matr.actualizar(matricula);
    }

    public void crear(Matricula matricula) {
        this.matr.crear(matricula);
    }

}
