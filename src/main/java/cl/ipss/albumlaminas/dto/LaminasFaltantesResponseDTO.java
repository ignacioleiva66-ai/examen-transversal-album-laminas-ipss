package cl.ipss.albumlaminas.dto;

import java.util.List;

/**
 * DTO de respuesta con el detalle de las laminas faltantes de un album.
 */
public class LaminasFaltantesResponseDTO {

    private Long albumId;
    private String albumNombre;
    private Integer totalLaminasEsperadas;
    private Integer totalFaltantes;
    private List<Integer> numerosFaltantes;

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

    public Integer getTotalLaminasEsperadas() {
        return totalLaminasEsperadas;
    }

    public void setTotalLaminasEsperadas(Integer totalLaminasEsperadas) {
        this.totalLaminasEsperadas = totalLaminasEsperadas;
    }

    public Integer getTotalFaltantes() {
        return totalFaltantes;
    }

    public void setTotalFaltantes(Integer totalFaltantes) {
        this.totalFaltantes = totalFaltantes;
    }

    public List<Integer> getNumerosFaltantes() {
        return numerosFaltantes;
    }

    public void setNumerosFaltantes(List<Integer> numerosFaltantes) {
        this.numerosFaltantes = numerosFaltantes;
    }
}
