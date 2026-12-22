package ky.edu.uce.avanzada.domain.repository;

import ky.edu.uce.avanzada.domain.model.Pasaporte;

public interface PasaporteRepository {

    public Pasaporte buscarporId(Integer id);

    public void eliminar(Integer id);

    public void actualizar(Pasaporte pasaporte);

    public void crear(Pasaporte pasaporte);

}
