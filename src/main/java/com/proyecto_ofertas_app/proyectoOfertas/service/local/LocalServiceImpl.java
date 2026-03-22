package com.proyecto_ofertas_app.proyectoOfertas.service.local;



import com.proyecto_ofertas_app.proyectoOfertas.dto.LocalRequest;
import com.proyecto_ofertas_app.proyectoOfertas.model.Role;
import com.proyecto_ofertas_app.proyectoOfertas.model.User;
import com.proyecto_ofertas_app.proyectoOfertas.repository.LocalRepository;
import com.proyecto_ofertas_app.proyectoOfertas.model.Local;
import com.proyecto_ofertas_app.proyectoOfertas.repository.RoleRepository;
import com.proyecto_ofertas_app.proyectoOfertas.repository.UserRepository;
import com.proyecto_ofertas_app.proyectoOfertas.security.UserDetailsImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class LocalServiceImpl implements LocalService {

    private final LocalRepository localRepository;
    private final UserRepository userRepository;

    @Autowired
    public LocalServiceImpl(LocalRepository localRepository,  UserRepository userRepository) {
        this.localRepository = localRepository;
        this.userRepository = userRepository;

    }

    @Transactional
    @Override
    public Local crearLocal(LocalRequest request, UserDetailsImpl userDetails) {

        User user = userRepository.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Local local = new Local();
        local.setNombreLocal(request.getNombreLocal());
        local.setDniLocal(request.getDniLocal());
        local.setDireccion(request.getDireccion());
        local.setCoordLocalLat(request.getCoordLocalLat());
        local.setCoordLocalLng(request.getCoordLocalLng());
        local.setHorario(request.getHorario());
        local.setUser(user);

        return localRepository.save(local);
    }

    //Modificacion parcial
    @Transactional
    public Optional<Local> modificarLocal (Long idLocal, Local modLocal){
        return localRepository.findById(idLocal).map(local -> {

            if (modLocal.getNombreLocal() != null) {
                local.setNombreLocal(modLocal.getNombreLocal());
            }
            if (modLocal.getDniLocal() != null){
                local.setDniLocal(modLocal.getDniLocal());
            }
            if (modLocal.getDireccion() != null) {
                local.setDireccion(modLocal.getDireccion());
            }
            if (modLocal.getHorario() != null) {
                local.setHorario(modLocal.getHorario());
            }
            if (modLocal.getCoordLocalLat() != null) {
                local.setCoordLocalLat(modLocal.getCoordLocalLat());
            }
            if (modLocal.getCoordLocalLng() != null) {
                local.setCoordLocalLat(modLocal.getCoordLocalLng());
            }
            return (local);
        });
    };

    //Eliminar
    @Override
    public boolean eliminarLocal (Long idLocal) {
        return localRepository.findById(idLocal).map(local -> {
            localRepository.delete(local);
            return true;
        }).orElse(false);
    }

    //Listar
    @Override
    public List<Local> verLocales () {
        return localRepository.findAll();
    }

}
