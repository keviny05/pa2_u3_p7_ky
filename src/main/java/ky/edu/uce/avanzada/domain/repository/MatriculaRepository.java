package ky.edu.uce.avanzada.domain.repository;

import ky.edu.uce.avanzada.domain.model.Matricula;

public interface MatriculaRepository {

    public Matricula buscarporId(Integer id);

    public void eliminar(Integer id);

    public void actualizar(Matricula matricula);

    public void crear(Matricula matricula);

}
