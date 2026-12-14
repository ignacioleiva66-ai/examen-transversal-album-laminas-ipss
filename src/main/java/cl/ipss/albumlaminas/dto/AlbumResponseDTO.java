package cl.ipss.albumlaminas.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * DTO de salida con los datos completos de un album y su informacion de auditoria.
 */
public class AlbumResponseDTO {

    private Long id;
    private String nombre;
    private String imagen;
    private LocalDate fechaLanzamiento;
    private String tipoLaminas;
    private Integer totalLaminasEsperadas;
    private Integer totalLaminasRegistradas;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaModificacion;
    private String creadoPor;
    private String modificadoPor;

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

    public Integer getTotalLaminasRegistradas() {
        return totalLaminasRegistradas;
    }

    public void setTotalLaminasRegistradas(Integer totalLaminasRegistradas) {
        this.totalLaminasRegistradas = totalLaminasRegistradas;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public LocalDateTime getFechaModificacion() {
        return fechaModificacion;
    }

    public void setFechaModificacion(LocalDateTime fechaModificacion) {
        this.fechaModificacion = fechaModificacion;
    }

    public String getCreadoPor() {
        return creadoPor;
    }

    public void setCreadoPor(String creadoPor) {
        this.creadoPor = creadoPor;
    }

    public String getModificadoPor() {
        return modificadoPor;
    }

    public void setModificadoPor(String modificadoPor) {
        this.modificadoPor = modificadoPor;
    }
}
