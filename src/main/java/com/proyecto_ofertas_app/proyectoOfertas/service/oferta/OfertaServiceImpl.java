package com.proyecto_ofertas_app.proyectoOfertas.service.oferta;

import com.proyecto_ofertas_app.proyectoOfertas.model.Oferta;
import com.proyecto_ofertas_app.proyectoOfertas.repository.OfertaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class OfertaServiceImpl implements OfertaService {

    private final OfertaRepository ofertaRepository;

    @Autowired
    public OfertaServiceImpl(OfertaRepository ofertaRepository) {
        this.ofertaRepository = ofertaRepository;
    }

    @Override
    public Oferta crearOferta(Oferta oferta) {
        return ofertaRepository.save(oferta);
    }

    //Modificacion completa
    @Transactional
    public Optional<Oferta> modificarOferta(long idOferta, Oferta nuevaOferta) {
        return ofertaRepository.findById(idOferta).map(oferta -> {
            oferta.setNombreProducto(nuevaOferta.getNombreProducto());
            oferta.setPrecioProducto(nuevaOferta.getPrecioProducto());
            oferta.setDescripcion(nuevaOferta.getDescripcion());
            oferta.setFechaLimite(nuevaOferta.getFechaLimite());
            oferta.setUrlImagen(nuevaOferta.getUrlImagen());
            return ofertaRepository.save(oferta);
        });         //Optional.empty();
    }

    //Modificacion parcial
    @Transactional
    public Optional<Oferta> patchOferta (long idOferta, Oferta nuevaOferta) {
        return ofertaRepository.findById(idOferta).map(oferta ->
        {
            if (nuevaOferta.getNombreProducto() != null) {
                oferta.setNombreProducto(nuevaOferta.getNombreProducto());
            }

            if (nuevaOferta.getPrecioProducto() != null) {
                oferta.setPrecioProducto(nuevaOferta.getPrecioProducto());
            }

            if (nuevaOferta.getDescripcion() != null) {
                oferta.setDescripcion(nuevaOferta.getDescripcion());
            }

            if (nuevaOferta.getFechaInicio() != null) {
                oferta.setFechaInicio(nuevaOferta.getFechaInicio());
            }

            if (nuevaOferta.getFechaLimite() != null) {
                oferta.setFechaLimite(nuevaOferta.getFechaLimite());
            }

            if (nuevaOferta.getUrlImagen() != null) {
                oferta.setUrlImagen(nuevaOferta.getUrlImagen());
            }
            return (oferta);
        });
    }


    @Override
    public void eliminarOferta(long idOferta) {
        ofertaRepository.deleteById(idOferta);
    }

    @Override
    public List<Oferta> verOferta(Oferta oferta) {
        return List.of();
    }



}

//@Transactional
//    public Optional<Oferta> modificarOferta(long id, Oferta nuevaOferta) {
//        return ofertaRepo.findById(id).map(oferta -> {
//            oferta.setTitulo(nuevaOferta.getTitulo());
//            oferta.setPrecio(nuevaOferta.getPrecio());
//            return ofertaRepo.save(oferta);
//        });
//    }

//Dónde poner @Transactional
//
//En métodos de servicio (no en controladores ni en repositorios).
//
//Generalmente en operaciones de escritura (crear, modificar, eliminar).
//
//Se puede poner a nivel de clase (@Transactional sobre OfertaServiceImpl), y aplica a todos los métodos.
//
//Podés configurar propagación
// (REQUIRED, REQUIRES_NEW, etc.) y aislamiento (READ_COMMITTED, SERIALIZABLE),
// pero con lo básico alcanza en la mayoría de apps.

//@Transactional
//public void actualizarOferta(Long id, Oferta nueva) {
//    Oferta oferta = ofertaRepo.findById(id)
//            .orElseThrow(() -> new RuntimeException("No existe la oferta"));
//
//    if (nueva.getTitulo() != null) oferta.setTitulo(nueva.getTitulo());
//    if (nueva.getPrecio() != null) oferta.setPrecio(nueva.getPrecio());
//    if (nueva.getDescripcion() != null) oferta.setDescripcion(nueva.getDescripcion());
//}