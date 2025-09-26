package com.proyecto_ofertas_app.proyectoOfertas.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDateTime;

@Entity
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCliente;
    private String nombreCliente;
    private String dni;
    private String email;
    private double coordUsuarioLat;
    private double coordUsuarioLng;
    private LocalDateTime fechaCreacion;

    public Cliente(Long idCliente, String nombreCliente, String dni, String email, double coordUsuarioLat, double coordUsuarioLng, LocalDateTime fechaCreacion) {
        this.idCliente = idCliente;
        this.nombreCliente = nombreCliente;
        this.dni = dni;
        this.email = email;
        this.coordUsuarioLat = coordUsuarioLat;
        this.coordUsuarioLng = coordUsuarioLng;
        this.fechaCreacion = fechaCreacion;
    }

    public Cliente () {

    }

    public Long getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(Long idCliente) {
        this.idCliente = idCliente;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getCoordUsuarioLat() {
        return coordUsuarioLat;
    }

    public void setCoordUsuarioLat(double coordUsuarioLat) {
        this.coordUsuarioLat = coordUsuarioLat;
    }

    public double getCoordUsuarioLng() {
        return coordUsuarioLng;
    }

    public void setCoordUsuarioLng(double coordUsuarioLng) {
        this.coordUsuarioLng = coordUsuarioLng;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }


}
/*@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    @Autowired
    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @PostMapping
    public Cliente crearCliente(@RequestBody Cliente cliente) {
        return clienteService.guardarCliente(cliente);
    }

    @GetMapping
    public List<Cliente> obtenerClientes() {
        return clienteService.listarClientes();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cliente> obtenerCliente(@PathVariable Long id) {
        return clienteService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public void eliminarCliente(@PathVariable Long id) {
        clienteService.eliminarCliente(id);
    }
}*/