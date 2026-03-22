package com.proyecto_ofertas_app.proyectoOfertas.service.oferta;

import com.proyecto_ofertas_app.proyectoOfertas.dto.OfertaRequest;
import com.proyecto_ofertas_app.proyectoOfertas.dto.OfertaResponse;
import com.proyecto_ofertas_app.proyectoOfertas.model.Local;
import com.proyecto_ofertas_app.proyectoOfertas.model.Oferta;
import com.proyecto_ofertas_app.proyectoOfertas.repository.LocalRepository;
import com.proyecto_ofertas_app.proyectoOfertas.repository.OfertaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class OfertaServiceImpl implements OfertaService {

    private final OfertaRepository ofertaRepository;
    private final LocalRepository localRepository;

    @Autowired
    public OfertaServiceImpl(OfertaRepository ofertaRepository, LocalRepository localRepository) {
        this.ofertaRepository = ofertaRepository;
        this.localRepository = localRepository;
    }

    //Crear
    @Override
    public Oferta crearOferta(OfertaRequest request) {
        Local local = localRepository.findById(request.getIdLocal())
                .orElseThrow(() -> new RuntimeException("Local no encontrado"));

        Oferta oferta = new Oferta();
        oferta.setNombreProducto(request.getNombreProducto());
        oferta.setPrecioProducto(request.getPrecioProducto());
        oferta.setDescripcion(request.getDescripcion());
        oferta.setFechaInicio(request.getFechaInicio());
        oferta.setFechaLimite(request.getFechaLimite());
        oferta.setUrlImagen(request.getUrlImagen());
        oferta.setLocal(local);

        return ofertaRepository.save(oferta);
    }

    //Modificacion
    @Transactional
    public Optional<Oferta> patchOferta(Long idOferta, Oferta modOferta) {
        return ofertaRepository.findById(idOferta).map(oferta ->
        {
            if (modOferta.getNombreProducto() != null) {
                oferta.setNombreProducto(modOferta.getNombreProducto());
            }

            if (modOferta.getPrecioProducto() != null) {
                oferta.setPrecioProducto(modOferta.getPrecioProducto());
            }

            if (modOferta.getDescripcion() != null) {
                oferta.setDescripcion(modOferta.getDescripcion());
            }

            if (modOferta.getFechaInicio() != null) {
                oferta.setFechaInicio(modOferta.getFechaInicio());
            }

            if (modOferta.getFechaLimite() != null) {
                oferta.setFechaLimite(modOferta.getFechaLimite());
            }

            if (modOferta.getUrlImagen() != null) {
                oferta.setUrlImagen(modOferta.getUrlImagen());
            }
            return (oferta);
        });
    }


    //delete
    @Override
    public boolean eliminarOferta(Long idOferta) {
        //primero se busca
        return ofertaRepository.findById(idOferta)
                //se mapea
                .map(oferta -> {
                    //eliminamos
                    ofertaRepository.delete(oferta);
                    //si se elimina retornamos "true"
                    return (true);
                }).orElse(false);
    }

    //ver
    @Override
    public List<Oferta> verOferta() {
        return ofertaRepository.findAll();
    }


    @Override
    public List<OfertaResponse> buscarOfertaActiva () {
        //Traemos las ofertas desde el repositorio
         List<Oferta> ofertas = ofertaRepository.findByFechaLimiteAfter(LocalDateTime.now());
         //las convertimos a un stream
         return ofertas.stream()
                 //el metodo map toma cada elemento del stream y lo convierte en un dato de tipo OfertaResponse(la estructura del DTO)
        .map(oferta -> OfertaResponse.builder()
                .nombreProducto(oferta.getNombreProducto())
                .precioProducto(oferta.getPrecioProducto())
                .descripcion(oferta.getDescripcion())
                .fechaLimite(oferta.getFechaLimite())
                .urlImagen(oferta.getUrlImagen())
                //Datos del local
                .nombreLocal(oferta.getLocal().getNombreLocal())
                .direccion(oferta.getLocal().getDireccion())
                .coordLocalLat(oferta.getLocal().getCoordLocalLat())
                .coordLocalLng(oferta.getLocal().getCoordLocalLng())
                .horario(oferta.getLocal().getHorario())
                .build()
        ).collect(Collectors.toList());
    }

}

    /*@Override
    public List<OfertaResponse> buscarOfertaActiva() {
        List<Oferta> ofertas = ofertaRepository.findByFechaLimiteAfter(LocalDateTime.now());
        List<OfertaResponse> lista = new ArrayList<>();
        for (Oferta oferta : ofertas) {
            OfertaResponse response = OfertaResponse.builder()
                    //datos de la oferta
                    .nombreProducto(oferta.getNombreProducto())
                    .precioProducto(oferta.getPrecioProducto())
                    .descripcion(oferta.getDescripcion())
                    .fechaLimite(oferta.getFechaLimite())
                    .urlImagen(oferta.getUrlImagen())
                    //Datos del local
                    .nombreLocal(oferta.getLocal().getNombreLocal())
                    .direccion(oferta.getLocal().getDireccion())
                    .coordLocalLat(oferta.getLocal().getCoordLocalLat())
                    .coordLocalLng(oferta.getLocal().getCoordLocalLng())
                    .horario(oferta.getLocal().getHorario())
                    .build();
            lista.add(response);
        }
        return (lista);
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
*/