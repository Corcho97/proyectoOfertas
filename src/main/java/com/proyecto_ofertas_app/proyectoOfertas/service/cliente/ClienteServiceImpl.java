package com.proyecto_ofertas_app.proyectoOfertas.service.cliente;

import com.proyecto_ofertas_app.proyectoOfertas.dto.ClienteRequest;
import com.proyecto_ofertas_app.proyectoOfertas.exception.ClienteNotFoundException;
import com.proyecto_ofertas_app.proyectoOfertas.model.Cliente;
import com.proyecto_ofertas_app.proyectoOfertas.model.Role;
import com.proyecto_ofertas_app.proyectoOfertas.model.User;
import com.proyecto_ofertas_app.proyectoOfertas.repository.ClienteRepository;
import com.proyecto_ofertas_app.proyectoOfertas.repository.RoleRepository;
import com.proyecto_ofertas_app.proyectoOfertas.repository.UserRepository;
import com.proyecto_ofertas_app.proyectoOfertas.security.UserDetailsImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepository;
    private final UserRepository userRepository;

    @Autowired
    public ClienteServiceImpl (ClienteRepository clienteRepository,
                              UserRepository userRepository) {
        this.clienteRepository = clienteRepository;
        this.userRepository = userRepository;
    }




    @Transactional
    @Override
    public Cliente crearCliente(ClienteRequest request, UserDetailsImpl userDetails) {

        User user = userRepository.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new ClienteNotFoundException("Usuario no encontrado"));

        Cliente cliente = new Cliente();
        cliente.setNombreCliente(request.getNombreCliente());
        cliente.setDni(request.getDni());
        cliente.setCoordClienteLat(request.getCoordUsuarioLat());
        cliente.setCoordClienteLng(request.getCoordUsuarioLng());
        cliente.setFechaCreacion(LocalDateTime.now());
        cliente.setUser(user);

        return clienteRepository.save(cliente);
    }


    @Transactional
    @Override
    public Optional <Cliente> patchCliente (Long idCliente, Cliente modCliente) {
        return clienteRepository.findById(idCliente).map(cliente -> {

           if (modCliente.getNombreCliente() != null) {
               cliente.setNombreCliente(modCliente.getNombreCliente());
           }
           if (modCliente.getDni() != null) {
               cliente.setDni(modCliente.getDni());
           }
           return (cliente);
        });
    }

    @Override
    public List<Cliente> verClientes () {
        return clienteRepository.findAll();
    }

    @Transactional
    @Override
    public void desactivarCliente (Long idCliente) {
        Cliente cliente = clienteRepository.findById(idCliente).orElseThrow(
                () -> new ClienteNotFoundException("Cliente no encontrado"));

        User user = cliente.getUser();
        user.setEnabled(false);
    }

}
