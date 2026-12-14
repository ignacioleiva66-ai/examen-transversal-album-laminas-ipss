package cl.ipss.albumlaminas.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidad que representa un album de laminas coleccionables en la base de datos.
 */
@Entity
@Table(name = "albums")
public class Album extends Auditable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String nombre;

    @Column(length = 500)
    private String imagen;

    @Column(name = "fecha_lanzamiento", nullable = false)
    private LocalDate fechaLanzamiento;

    @Column(name = "tipo_laminas", nullable = false, length = 150)
    private String tipoLaminas;

    @Column(name = "total_laminas_esperadas", nullable = false)
    private Integer totalLaminasEsperadas;

    @OneToMany(mappedBy = "album", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Lamina> laminas = new ArrayList<>();

    public Album() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

    public LocalDate getFechaLanzamiento() {
        return fechaLanzamiento;
    }

    public void setFechaLanzamiento(LocalDate fechaLanzamiento) {
        this.fechaLanzamiento = fechaLanzamiento;
    }

    public String getTipoLaminas() {
        return tipoLaminas;
    }

    public void setTipoLaminas(String tipoLaminas) {
        this.tipoLaminas = tipoLaminas;
    }

    public Integer getTotalLaminasEsperadas() {
        return totalLaminasEsperadas;
    }

    public void setTotalLaminasEsperadas(Integer totalLaminasEsperadas) {
        this.totalLaminasEsperadas = totalLaminasEsperadas;
    }

    public List<Lamina> getLaminas() {
        return laminas;
    }

    public void setLaminas(List<Lamina> laminas) {
        this.laminas = laminas;
    }
}
