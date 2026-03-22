package com.proyecto_ofertas_app.proyectoOfertas.controller;

import com.proyecto_ofertas_app.proyectoOfertas.dto.OfertaRequest;
import com.proyecto_ofertas_app.proyectoOfertas.dto.OfertaResponse;
import com.proyecto_ofertas_app.proyectoOfertas.model.Local;
import com.proyecto_ofertas_app.proyectoOfertas.model.Oferta;
import com.proyecto_ofertas_app.proyectoOfertas.model.User;
import com.proyecto_ofertas_app.proyectoOfertas.repository.OfertaRepository;
import com.proyecto_ofertas_app.proyectoOfertas.service.oferta.OfertaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping ("/ofertas")
public class OfertaController {

    private final OfertaService ofertaService;

    public OfertaController(OfertaService ofertaService) {
        this.ofertaService = ofertaService;
    }

    @PostMapping
    public ResponseEntity<Oferta> crearOferta(@RequestBody OfertaRequest request) {
        Oferta nuevaOferta = ofertaService.crearOferta(request);
        return ResponseEntity.ok(nuevaOferta);
    }

    @PatchMapping ("/{idOferta}")
    public ResponseEntity<Oferta> patchOferta (@PathVariable Long idOferta, @RequestBody Oferta modOferta) {
        return ofertaService.patchOferta(idOferta, modOferta)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    @DeleteMapping ("/{idOferta}")
    public ResponseEntity<Void> eliminarOferta (@PathVariable Long idOferta) {
        boolean eliminarOferta = ofertaService.eliminarOferta(idOferta);
                return eliminarOferta ? ResponseEntity.noContent().build()
                                      : ResponseEntity.notFound().build();

    }

    @GetMapping("/ofertas-activas")
    public ResponseEntity<List<OfertaResponse>> verOferta()
    {
        List<OfertaResponse> responses = ofertaService.buscarOfertaActiva();
        return ResponseEntity.ok(responses);
    }

}
