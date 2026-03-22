package com.proyecto_ofertas_app.proyectoOfertas.service.geo;


import com.proyecto_ofertas_app.proyectoOfertas.dto.LocRequest;
import com.proyecto_ofertas_app.proyectoOfertas.dto.LocResponse;
import com.proyecto_ofertas_app.proyectoOfertas.model.Cliente;
import com.proyecto_ofertas_app.proyectoOfertas.model.Local;
import com.proyecto_ofertas_app.proyectoOfertas.model.User;
import com.proyecto_ofertas_app.proyectoOfertas.repository.ClienteRepository;
import com.proyecto_ofertas_app.proyectoOfertas.repository.LocalRepository;
import com.proyecto_ofertas_app.proyectoOfertas.repository.UserRepository;
import com.proyecto_ofertas_app.proyectoOfertas.security.UserDetailsImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class LocationServiceImpl implements LocationService {

    private final LocalRepository localRepository;
    private final ClienteRepository clienteRepository;
    private final UserRepository userRepository;

    @Override
    public void actualizarUbicacionLocal(LocRequest locRequest, UserDetailsImpl userDetails) {

        User user = userRepository.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Local local = localRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("No existe el local"));

        local.setCoordLocalLat(locRequest.getLat());
        local.setCoordLocalLng(locRequest.getLng());

        localRepository.save(local);
    }

    @Override
    public LocResponse actualizarUbicacionCliente(LocRequest locRequest, UserDetailsImpl userDetails) {

        User user = userRepository.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Cliente cliente = clienteRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        cliente.setCoordClienteLat(locRequest.getLat());
        cliente.setCoordClienteLng(locRequest.getLng());

        clienteRepository.save(cliente);

        return LocResponse.builder()
                .lat(cliente.getCoordClienteLat())
                .lng(cliente.getCoordClienteLng())
                .build();
    }
}
