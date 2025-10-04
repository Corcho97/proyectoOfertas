package com.proyecto_ofertas_app.proyectoOfertas.service.local;



import com.proyecto_ofertas_app.proyectoOfertas.repository.LocalRepository;
import com.proyecto_ofertas_app.proyectoOfertas.model.Local;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class LocalServiceImpl implements LocalService {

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

    //Modificacion parcial
    @Transactional
    @Override
    public Optional<Local> modificarLocal (String cuit, Local modLocal){
        return localRepository.findByCuit(cuit).map(local -> {

            if (modLocal.getNombreLocal() != null) {
                local.setNombreLocal(modLocal.getNombreLocal());
            }
            if (modLocal.getCuit() != null) {
                local.setCuit(modLocal.getCuit());
            }
            if (modLocal.getEmail() != null) {
                local.setCuit(modLocal.getCuit());
            }
            if (modLocal.getDireccion() != null) {
                local.setDireccion(modLocal.getDireccion());
            }
            if (modLocal.getHorario() != null) {
                local.setHorario(modLocal.getHorario());
            }
            return (local);
        });
    };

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
