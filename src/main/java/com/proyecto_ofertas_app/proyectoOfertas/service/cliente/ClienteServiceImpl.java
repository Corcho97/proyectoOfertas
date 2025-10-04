package com.proyecto_ofertas_app.proyectoOfertas.service.cliente;

import com.proyecto_ofertas_app.proyectoOfertas.model.Cliente;
import com.proyecto_ofertas_app.proyectoOfertas.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepository;

    @Autowired
    public ClienteServiceImpl(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @Override
    public Cliente crearCliente (Cliente cliente) {
        return clienteRepository.save(cliente);
    }


    @Transactional
    @Override
    public Optional<Cliente> patchCliente (Long idCliente, Cliente modCliente) {
        return clienteRepository.findById(idCliente).map(cliente -> {

           if (modCliente.getNombreCliente() != null) {
               cliente.setNombreCliente(modCliente.getNombreCliente());
           }
           if (modCliente.getDni() != null) {
               cliente.setDni(modCliente.getDni());
           }
           if (modCliente.getEmail() != null) {
               cliente.setEmail(modCliente.getEmail());
           }
           return (cliente);
        });
    }

    @Override
    public List<Cliente> verClientes () {
        return clienteRepository.findAll();
    }

    @Override
    public void eliminarCliente (String dni) {
        clienteRepository.deleteByDni(dni);
    };
}
