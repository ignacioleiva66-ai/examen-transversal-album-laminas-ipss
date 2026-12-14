package cl.ipss.albumlaminas.dto;

import java.util.List;

/**
 * DTO de respuesta con el listado de laminas repetidas de un album
 * y el resumen total de copias repetidas.
 */
public class LaminasRepetidasResponseDTO {

    private Long albumId;
    private String albumNombre;
    private Integer totalLaminasDistintasRepetidas;
    private Integer totalCopiasRepetidas;
    private List<LaminaRepetidaItemDTO> repetidas;

    public Long getAlbumId() {
        return albumId;
    }

    public void setAlbumId(Long albumId) {
        this.albumId = albumId;
    }

    public String getAlbumNombre() {
        return albumNombre;
    }

    public void setAlbumNombre(String albumNombre) {
        this.albumNombre = albumNombre;
    }

    public Integer getTotalLaminasDistintasRepetidas() {
        return totalLaminasDistintasRepetidas;
    }

    public void setTotalLaminasDistintasRepetidas(Integer totalLaminasDistintasRepetidas) {
        this.totalLaminasDistintasRepetidas = totalLaminasDistintasRepetidas;
    }

    public Integer getTotalCopiasRepetidas() {
        return totalCopiasRepetidas;
    }

    public void setTotalCopiasRepetidas(Integer totalCopiasRepetidas) {
        this.totalCopiasRepetidas = totalCopiasRepetidas;
    }

    public List<LaminaRepetidaItemDTO> getRepetidas() {
        return repetidas;
    }

    public void setRepetidas(List<LaminaRepetidaItemDTO> repetidas) {
        this.repetidas = repetidas;
    }
}
