package com.proyecto_ofertas_app.proyectoOfertas.service;



import com.proyecto_ofertas_app.proyectoOfertas.repository.LocalRepository;
import com.proyecto_ofertas_app.proyectoOfertas.model.Local;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public abstract class LocalServiceImpl implements LocalService {

    public final LocalRepository localRepository;

    @Autowired
    public LocalServiceImpl(LocalRepository localRepository) {
        this.localRepository = localRepository;
    }
    //Crear
    @Override
    public Local crearLocal (Local local) {
        return localRepository.save(local);
    }
    //Modificar
    @Override
    public Optional<Local> modificarLocal (String cuit) {
        return localRepository.findByCuit(cuit);
    }
    //Eliminar
    @Override
    public void eliminarLocal (String cuit) {
        localRepository.deleteByCuit(cuit);
    }
    //Listar
    @Override
    public List<Local> verLocales () {
        return localRepository.findAll();
    }

}
