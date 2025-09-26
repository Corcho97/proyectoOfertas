package com.proyecto_ofertas_app.proyectoOfertas.service;

import com.proyecto_ofertas_app.proyectoOfertas.model.Cliente;
import com.proyecto_ofertas_app.proyectoOfertas.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public abstract class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepository;

    @Autowired
    public ClienteServiceImpl(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @Override
    public Cliente crearCliente (Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    @Override
    public Optional<Cliente> modificarCliente (String dni) {
        return clienteRepository.findByDni(dni);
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
//*    private final ClienteRepository clienteRepository;
//
//    @Autowired
//    public ClienteServiceImpl(ClienteRepository clienteRepository) {
//        this.clienteRepository = clienteRepository;
//    }
//
//    @Override
//    public Cliente guardarCliente(Cliente cliente) {
//        return clienteRepository.save(cliente);
//    }
//
//    @Override
//    public List<Cliente> listarClientes() {
//        return clienteRepository.findAll();
//    }
//
//    @Override
//    public Optional<Cliente> buscarPorId(Long id) {
//        return clienteRepository.findById(id);
//    }
//
//    @Override
//    public void eliminarCliente(Long id) {
//        clienteRepository.deleteById(id);
//    }
//}*//