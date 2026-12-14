package cl.ipss.albumlaminas.dto;

import jakarta.validation.constraints.*;

/**
 * DTO de entrada para registrar o actualizar una lamina dentro de un album.
 */
public class LaminaRequestDTO {

    @NotNull(message = "El numero de la lamina es obligatorio.")
    @Min(value = 1, message = "El numero de lamina debe ser mayor o igual a 1.")
    private Integer numero;

    @NotBlank(message = "El nombre de la lamina es obligatorio.")
    @Size(min = 2, max = 120, message = "El nombre debe tener entre 2 y 120 caracteres.")
    private String nombre;

    @NotBlank(message = "El tipo de lamina es obligatorio (ej. Normal, Especial, Holografica).")
    @Size(min = 2, max = 60, message = "El tipo debe tener entre 2 y 60 caracteres.")
    private String tipo;

    @NotNull(message = "La cantidad es obligatoria.")
    @Min(value = 0, message = "La cantidad no puede ser negativa.")
    @Max(value = 500, message = "La cantidad no puede superar 500 unidades.")
    private Integer cantidad;

    @Size(max = 500, message = "La ruta de foto no puede superar 500 caracteres.")
    private String fotoRuta;

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public String getFotoRuta() {
        return fotoRuta;
    }

    public void setFotoRuta(String fotoRuta) {
        this.fotoRuta = fotoRuta;
    }
}
