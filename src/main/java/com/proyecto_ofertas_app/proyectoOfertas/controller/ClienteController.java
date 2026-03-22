package com.proyecto_ofertas_app.proyectoOfertas.controller;

import com.proyecto_ofertas_app.proyectoOfertas.dto.ClienteRequest;
import com.proyecto_ofertas_app.proyectoOfertas.dto.LocRequest;
import com.proyecto_ofertas_app.proyectoOfertas.dto.LocResponse;
import com.proyecto_ofertas_app.proyectoOfertas.model.Cliente;
import com.proyecto_ofertas_app.proyectoOfertas.model.User;
import com.proyecto_ofertas_app.proyectoOfertas.security.UserDetailsImpl;
import com.proyecto_ofertas_app.proyectoOfertas.service.cliente.ClienteService;
import com.proyecto_ofertas_app.proyectoOfertas.service.geo.LocationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping ("/clientes")
public class ClienteController {

    //Inyeccion por constructor
    //se inyecta la interface, no la Implementacion
    private final ClienteService clienteService;
    private final LocationService locationService;

    public ClienteController(ClienteService clienteService,  LocationService locationService) {
        this.clienteService = clienteService;
        this.locationService = locationService;
    }

    @PostMapping
    public ResponseEntity<Cliente> crearCliente(
            @RequestBody ClienteRequest request,
            @AuthenticationPrincipal UserDetailsImpl userDetails) {
        Cliente nuevoCliente = clienteService.crearCliente(request, userDetails);
        return ResponseEntity.ok(nuevoCliente);
    }

    @PatchMapping("/{idCliente}")
    public ResponseEntity<Cliente> patchCliente (@PathVariable Long idCliente, @RequestBody Cliente modCliente) {
        return clienteService.patchCliente(idCliente, modCliente)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    @GetMapping
    public ResponseEntity<List<Cliente>> verClientes () {
        List<Cliente> listaCliente = clienteService.verClientes();
        //verificacion para saber la lista contiene datos
        //isEmpty() tiene por defecto el "true" en lista vacia
        if (listaCliente.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(listaCliente);
    }

    @DeleteMapping ("/{idCliente}")
    public ResponseEntity<Void> desactivarCliente (@PathVariable Long idCliente) {

        clienteService.desactivarCliente(idCliente);

        return ResponseEntity.noContent().build();

    }

    @PatchMapping("/ubicacion")
    public ResponseEntity<LocResponse> actualizarUbicacion (
            @Valid @RequestBody LocRequest dto,
            @AuthenticationPrincipal UserDetailsImpl userDetails) {

        LocResponse ubicacion = locationService.actualizarUbicacionCliente(dto, userDetails);

        return ResponseEntity.ok(ubicacion);
    }

}






    //@RestController
//@RequestMapping("/entidades")
//public class EntidadController {
//
//    private final EntidadService entidadService;
//
//    public EntidadController(EntidadService entidadService) {
//        this.entidadService = entidadService;
//    }
//
//    @GetMapping
//    public List<Entidad> listarTodos() {
//        return entidadService.listarTodos();
//    }
    //    @PatchMapping("/{id}")
//    public ResponseEntity<Entidad> patchEntidad(@PathVariable Long id, @RequestBody Entidad entidad) {
//        return entidadService.patchEntidad(id, entidad)
//                .map(ResponseEntity::ok)
//                .orElse(ResponseEntity.notFound().build());
//    }

//
//    @GetMapping("/{id}")
//    public ResponseEntity<Entidad> buscarPorId(@PathVariable Long id) {
//        return entidadService.buscarPorId(id)
//                .map(ResponseEntity::ok)
//                .orElse(ResponseEntity.notFound().build());
//    }
//
//    @PostMapping
//    public Entidad crearEntidad(@RequestBody Entidad entidad) {
//        return entidadService.crearEntidad(entidad);
//    }
//
//    @PutMapping("/{id}")
//    public ResponseEntity<Entidad> actualizarEntidad(@PathVariable Long id, @RequestBody Entidad entidad) {
//        return entidadService.actualizarEntidad(id, entidad)
//                .map(ResponseEntity::ok)
//                .orElse(ResponseEntity.notFound().build());
//    }
//

//


//cambio de dato en columna mysql MODIFY nombre_columna nuevo_tipo;


