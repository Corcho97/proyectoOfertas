package com.proyecto_ofertas_app.proyectoOfertas.controller;

import com.proyecto_ofertas_app.proyectoOfertas.model.Cliente;
import com.proyecto_ofertas_app.proyectoOfertas.service.cliente.ClienteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
public class ClienteController {

    private final ClienteService clienteService;


    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @PostMapping
    public Cliente crearCliente (@RequestBody Cliente cliente) {
        return clienteService.crearCliente(cliente);
    }

    @PatchMapping("/{idCliente}")
    public ResponseEntity<Cliente> patchCliente (@PathVariable Long idCliente, @RequestBody Cliente modCliente) {
        return clienteService.patchCliente(idCliente, modCliente)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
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
//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> eliminarEntidad(@PathVariable Long id) {
//        if (entidadService.eliminarEntidad(id)) {
//            return ResponseEntity.noContent().build();
//        }
//        return ResponseEntity.notFound().build();
//    }
//}

//cambio de dato en columna mysql MODIFY nombre_columna nuevo_tipo;

}
