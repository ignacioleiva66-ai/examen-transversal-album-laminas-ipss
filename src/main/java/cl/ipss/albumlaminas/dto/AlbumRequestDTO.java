package cl.ipss.albumlaminas.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

/**
 * DTO de entrada para crear o actualizar un album.
 */
public class AlbumRequestDTO {

    @NotBlank(message = "El nombre del album es obligatorio.")
    @Size(min = 2, max = 120, message = "El nombre debe tener entre 2 y 120 caracteres.")
    private String nombre;

    @Size(max = 500, message = "La URL o ruta de imagen no puede superar 500 caracteres.")
    private String imagen;

    @NotNull(message = "La fecha de lanzamiento es obligatoria.")
    @PastOrPresent(message = "La fecha de lanzamiento no puede ser futura.")
    private LocalDate fechaLanzamiento;

    @NotBlank(message = "El tipo de laminas es obligatorio.")
    @Size(min = 3, max = 150, message = "El tipo de laminas debe tener entre 3 y 150 caracteres.")
    private String tipoLaminas;

    @NotNull(message = "El total de laminas esperadas es obligatorio.")
    @Min(value = 1, message = "El album debe tener al menos 1 lamina esperada.")
    @Max(value = 2000, message = "El total de laminas esperadas no puede superar 2000.")
    private Integer totalLaminasEsperadas;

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
}
