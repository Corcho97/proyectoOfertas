package com.proyecto_ofertas_app.proyectoOfertas.service.OfertaGuardada;

import com.proyecto_ofertas_app.proyectoOfertas.dto.OfertaGuardadaRequest;
import com.proyecto_ofertas_app.proyectoOfertas.dto.OfertaResponse;
import com.proyecto_ofertas_app.proyectoOfertas.model.Cliente;
import com.proyecto_ofertas_app.proyectoOfertas.model.Oferta;
import com.proyecto_ofertas_app.proyectoOfertas.model.OfertaGuardada;
import com.proyecto_ofertas_app.proyectoOfertas.model.User;
import com.proyecto_ofertas_app.proyectoOfertas.repository.ClienteRepository;
import com.proyecto_ofertas_app.proyectoOfertas.repository.OfertaGuardadaRepository;
import com.proyecto_ofertas_app.proyectoOfertas.repository.OfertaRepository;
import com.proyecto_ofertas_app.proyectoOfertas.repository.UserRepository;
import com.proyecto_ofertas_app.proyectoOfertas.security.UserDetailsImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OfertaGuardadaServiceImpl implements OfertaGuardadaService {
    private final OfertaGuardadaRepository ofertaGuardadaRepository;
    private final ClienteRepository clienteRepository;
    private final OfertaRepository ofertaRepository;
    private final UserRepository userRepository;


    @Autowired
    public OfertaGuardadaServiceImpl(OfertaGuardadaRepository ofertaGuardadaRepository,
                                     ClienteRepository clienteRepository,
                                     OfertaRepository ofertaRepository,
                                     UserRepository userRepository) {
        this.ofertaGuardadaRepository = ofertaGuardadaRepository;
        this.clienteRepository = clienteRepository;
        this.ofertaRepository = ofertaRepository;
        this.userRepository = userRepository;
    }

    @Override
    public OfertaGuardada guardarOferta(OfertaGuardadaRequest request) {
        Cliente cliente = clienteRepository.findById(request.getIdCliente())
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        Oferta oferta = ofertaRepository.findById(request.getIdOferta())
                .orElseThrow(() -> new RuntimeException("Oferta no encontrada"));

        // Verificamos que la oferta sigue activa
        if (oferta.getFechaLimite().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("La oferta ya no está disponible");
        }

        OfertaGuardada ofertaGuardada = new OfertaGuardada();
        ofertaGuardada.setCliente(cliente);
        ofertaGuardada.setOferta(oferta);
        ofertaGuardada.setFechaGuardado(LocalDateTime.now());

        return ofertaGuardadaRepository.save(ofertaGuardada);
    }

    @Override
    public boolean eliminarOfertaGuardada(Long idOfertaGuardada) {
        return ofertaGuardadaRepository.findById(idOfertaGuardada).map(og -> {
            ofertaGuardadaRepository.delete(og);
            return true;
        }).orElse(false);
    }

    @Override
    public List<OfertaResponse> verOfertasActivasDeCliente(UserDetailsImpl userDetails) {

        User user = userRepository.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Cliente cliente = clienteRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        List<OfertaGuardada> ofertaGuardadas = ofertaGuardadaRepository
                .findByClienteIdClienteAndOfertaFechaLimiteAfter(cliente.getIdCliente(), LocalDateTime.now());

        return ofertaGuardadas.stream()
                .map(ofertaGuardada -> OfertaResponse.builder()
                        //Datos de la oferta
                        .nombreProducto(ofertaGuardada.getOferta().getNombreProducto())
                        .precioProducto(ofertaGuardada.getOferta().getPrecioProducto())
                        .descripcion(ofertaGuardada.getOferta().getDescripcion())
                        .fechaLimite(ofertaGuardada.getOferta().getFechaLimite())
                        .urlImagen(ofertaGuardada.getOferta().getUrlImagen())
                        //Datos del local
                        .nombreLocal(ofertaGuardada.getOferta().getLocal().getNombreLocal())
                        .direccion(ofertaGuardada.getOferta().getLocal().getDireccion())
                        .coordLocalLat(ofertaGuardada.getOferta().getLocal().getCoordLocalLat())
                        .coordLocalLng(ofertaGuardada.getOferta().getLocal().getCoordLocalLng())
                        .horario(ofertaGuardada.getOferta().getLocal().getHorario())
                        .build()
                ).collect(Collectors.toList());
    }
}
