package com.proyecto_ofertas_app.proyectoOfertas.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table (name = "locales")
public class Local {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column (name = "id_local")
    private Long idLocal;

    @Column(name = "nombre_local", nullable = false, length = 50)
    private String nombreLocal;

    @Column(name = "dni_local")
    private String dniLocal;

    private String direccion;

    @Column(name = "coord_local_lat")
    private Double coordLocalLat;

    @Column(name = "coord_local_lng")
    private Double coordLocalLng;

    private String horario;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario", nullable = false, unique = true)
    @JsonIgnore
    private User user;

    public Local(String nombreLocal, String dniLocal, String direccion, Double coordLocalLat, Double coordLocalLng, String horario) {
        this.nombreLocal = nombreLocal;
        this.dniLocal = dniLocal;
        this.direccion = direccion;
        this.coordLocalLat = coordLocalLat;
        this.coordLocalLng = coordLocalLng;
        this.horario = horario;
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

    public String getDniLocal() {
        return dniLocal;
    }

    public void setDniLocal(String dniLocal) {
        this.dniLocal = dniLocal;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public Double getCoordLocalLat() {
        return coordLocalLat;
    }

    public void setCoordLocalLat(Double coordLocalLat) {
        this.coordLocalLat = coordLocalLat;
    }

    public Double getCoordLocalLng() {
        return coordLocalLng;
    }

    public void setCoordLocalLng(Double coordLocalLng) {
        this.coordLocalLng = coordLocalLng;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public User getUser() {
        return user;
    }
    public void setUser(User user) {
        this.user = user;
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
