package ky.edu.uce.avanzada.domain.repository;

import ky.edu.uce.avanzada.domain.model.Persona;

public interface PersonaRepository {

    public Persona buscarporId(Integer id);

    public void eliminar(Integer id);

    public void actualizar(Persona persona);

    public void crear(Persona persona);

}
