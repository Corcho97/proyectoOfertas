package com.proyecto_ofertas_app.proyectoOfertas.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Local {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idLocal;
    private String nombreLocal;
    private String cuit;
    private String email;
    private String direccion;
    private double coordLocalLat;
    private double coordLocalLng;
    private String horario;
    private String contraseñaLocal;

    public Local(Long idLocal, String nombreLocal, String cuit, String email, String direccion, double coordLocalLat, double coordLocalLng, String horario, String contraseñaLocal) {
        this.idLocal = idLocal;
        this.nombreLocal = nombreLocal;
        this.cuit = cuit;
        this.email = email;
        this.direccion = direccion;
        this.coordLocalLat = coordLocalLat;
        this.coordLocalLng = coordLocalLng;
        this.horario = horario;
        this.contraseñaLocal = contraseñaLocal;
    }

    public Local () {

    }



    public void setIdLocal(Long idLocal) {
        this.idLocal = idLocal;
    }

    public Long getIdLocal() {
        return idLocal;
    }

    public String getNombreLocal() {
        return nombreLocal;
    }

    public void setNombreLocal(String nombreLocal) {
        this.nombreLocal = nombreLocal;
    }

    public String getCuit() {
        return cuit;
    }

    public void setCuit(String cuit) {
        this.cuit = cuit;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public double getCoordLocalLat() {
        return coordLocalLat;
    }

    public void setCoordLocalLat(double coordLocalLat) {
        this.coordLocalLat = coordLocalLat;
    }

    public double getCoordLocalLng() {
        return coordLocalLng;
    }

    public void setCoordLocalLng(double coordLocalLng) {
        this.coordLocalLng = coordLocalLng;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public void setContraseñaLocal(String contraseñaLocal) {
        this.contraseñaLocal = contraseñaLocal;
    }


    //FOREIGN KEY (id_local) REFERENCES Locales(id_local)
   // FOREIGN KEY (id_cliente) REFERENCES Clientes(id_cliente),
    //FOREIGN KEY (id_oferta) REFERENCES Ofertas(id_oferta)

    //REPOSITORIOS QUE DEBO CREAR
    //public interface OfertaRepository extends JpaRepository<Oferta, Long> {}
    //public interface OfertasTomadasRepository extends JpaRepository<OfertasTomadas, Long>


    //@Entity
    //@Table(name = "ofertas_tomadas")
    //public class OfertasTomadas {
    //
    //    @Id
    //    @GeneratedValue(strategy = GenerationType.IDENTITY)
    //    private Long id;
    //
    //    @ManyToOne
    //    @JoinColumn(name = "id_cliente", nullable = false)
    //    private Cliente cliente;
    //
    //    @ManyToOne
    //    @JoinColumn(name = "id_oferta", nullable = false)
    //    private Oferta oferta;
    //
    //    private Integer cantidad;
    //
    //    private LocalDateTime fechaTomada = LocalDateTime.now();
    //
    //    // Getters y setters
    //}
    
    //@Service
    //public class OfertasService {
    //
    //    private final ClienteRepository clienteRepo;
    //    private final OfertaRepository ofertaRepo;
    //    private final OfertasTomadasRepository tomadasRepo;
    //
    //    public OfertasService (ClienteRepository clienteRepo, OfertaRepository ofertaRepo, OfertasTomadasRepository tomadasRepo) {
    //        this.clienteRepo = clienteRepo;
    //        this.ofertaRepo = ofertaRepo;
    //        this.tomadasRepo = tomadasRepo;
    //    }
    //
    //    public OfertasTomadas tomarOferta(Long idCliente, Long idOferta, int cantidad) {
    //        Cliente cliente = clienteRepo.findById(idCliente)
    //                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
    //
    //        Oferta oferta = ofertaRepo.findById(idOferta)
    //                .orElseThrow(() -> new RuntimeException("Oferta no encontrada"));
    //
    //        OfertasTomadas tomada = new OfertasTomadas();
    //        tomada.setCliente(cliente);
    //        tomada.setOferta(oferta);
    //        tomada.setCantidad(cantidad);
    //
    //        return tomadasRepo.save(tomada);
    //    }
    //}
}
