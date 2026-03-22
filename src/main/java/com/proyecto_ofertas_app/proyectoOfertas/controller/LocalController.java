package com.proyecto_ofertas_app.proyectoOfertas.controller;

import com.proyecto_ofertas_app.proyectoOfertas.dto.LocRequest;
import com.proyecto_ofertas_app.proyectoOfertas.dto.LocalRequest;
import com.proyecto_ofertas_app.proyectoOfertas.model.Local;
import com.proyecto_ofertas_app.proyectoOfertas.model.User;
import com.proyecto_ofertas_app.proyectoOfertas.security.UserDetailsImpl;
import com.proyecto_ofertas_app.proyectoOfertas.service.geo.LocationService;
import com.proyecto_ofertas_app.proyectoOfertas.service.local.LocalService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping ("/locales")
public class LocalController {

    private final LocalService localService;
    private final LocationService locationService;

    public LocalController (LocalService localService, LocationService locationService) {
        this.localService = localService;
        this.locationService = locationService;
    }

    @PostMapping
    public ResponseEntity<Local> crearLocal(
            @RequestBody LocalRequest request,
            @AuthenticationPrincipal UserDetailsImpl user) {
        Local nuevoLocal = localService.crearLocal(request, user);
        return ResponseEntity.ok(nuevoLocal);
    }


    @PatchMapping("/{idLocal}")
    public ResponseEntity<Local> modificarLocal(@PathVariable Long idLocal, @RequestBody Local modLocal) {
        return localService.modificarLocal(idLocal, modLocal)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping ("/{idLocal}")
    public ResponseEntity<Void> eliminarLocal (@PathVariable Long idLocal) {
        boolean clienteEliminado = localService.eliminarLocal(idLocal);
        return clienteEliminado ? ResponseEntity.noContent().build()
                                : ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<List<Local>> verLocales () {
        List<Local> listaLocales = localService.verLocales();
        //Si no existen elementos en la lista
        if (listaLocales.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(listaLocales);

    }

    //metodo para gestionar geolocalizacion
    @PatchMapping("/ubicacion")
    public ResponseEntity<String> actualizarUbicacion (
            @Valid @RequestBody LocRequest dto,
            @AuthenticationPrincipal UserDetailsImpl userDetails) {

                locationService.actualizarUbicacionLocal(dto, userDetails);
                return ResponseEntity.ok("Ubicación actualizada");
    }

}