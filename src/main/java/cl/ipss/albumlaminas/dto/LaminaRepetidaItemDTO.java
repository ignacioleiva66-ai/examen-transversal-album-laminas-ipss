package cl.ipss.albumlaminas.dto;

/**
 * Representa una lamina repetida y la cantidad exacta de copias repetidas.
 */
public class LaminaRepetidaItemDTO {

    private Long laminaId;
    private Integer numero;
    private String nombre;
    private String tipo;
    private Integer cantidadTotal;
    private Integer cantidadRepetidas;

    public Long getLaminaId() {
        return laminaId;
    }

    public void setLaminaId(Long laminaId) {
        this.laminaId = laminaId;
    }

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

    public Integer getCantidadTotal() {
        return cantidadTotal;
    }

    public void setCantidadTotal(Integer cantidadTotal) {
        this.cantidadTotal = cantidadTotal;
    }

    public Integer getCantidadRepetidas() {
        return cantidadRepetidas;
    }

    public void setCantidadRepetidas(Integer cantidadRepetidas) {
        this.cantidadRepetidas = cantidadRepetidas;
    }
}
