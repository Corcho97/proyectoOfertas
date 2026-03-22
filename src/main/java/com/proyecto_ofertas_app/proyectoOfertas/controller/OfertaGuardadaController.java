package com.proyecto_ofertas_app.proyectoOfertas.controller;

import com.proyecto_ofertas_app.proyectoOfertas.dto.OfertaGuardadaRequest;
import com.proyecto_ofertas_app.proyectoOfertas.dto.OfertaResponse;
import com.proyecto_ofertas_app.proyectoOfertas.model.OfertaGuardada;
import com.proyecto_ofertas_app.proyectoOfertas.model.User;
import com.proyecto_ofertas_app.proyectoOfertas.security.UserDetailsImpl;
import com.proyecto_ofertas_app.proyectoOfertas.service.OfertaGuardada.OfertaGuardadaService;
import io.jsonwebtoken.security.Message;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping ("/ofertas-guardadas")
public class OfertaGuardadaController {



        private final OfertaGuardadaService ofertaGuardadaService;

        public OfertaGuardadaController(OfertaGuardadaService ofertaGuardadaService) {
            this.ofertaGuardadaService = ofertaGuardadaService;
        }

        @PostMapping
        public ResponseEntity<OfertaGuardada> guardarOferta(@RequestBody OfertaGuardadaRequest request) {
            OfertaGuardada ofertaGuardada = ofertaGuardadaService.guardarOferta(request);
            return ResponseEntity.ok(ofertaGuardada);
        }

        @DeleteMapping("/{idOfertaGuardada}")
        public ResponseEntity<Void> eliminarOfertaGuardada(@PathVariable Long idOfertaGuardada) {
            boolean eliminado = ofertaGuardadaService.eliminarOfertaGuardada(idOfertaGuardada);
            return eliminado ? ResponseEntity.noContent().build()
                    : ResponseEntity.notFound().build();
        }

        @GetMapping("/cliente")
        public ResponseEntity<List<OfertaResponse>> verOfertasActivas(
            @AuthenticationPrincipal UserDetailsImpl userDetails) {
        List<OfertaResponse> listaOfertasGuardadas = ofertaGuardadaService.verOfertasActivasDeCliente(userDetails);
        if (listaOfertasGuardadas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(listaOfertasGuardadas);}

}

