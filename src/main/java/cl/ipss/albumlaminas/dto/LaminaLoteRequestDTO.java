package cl.ipss.albumlaminas.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

/**
 * DTO para recibir un listado de laminas y realizar carga masiva en un album.
 */
public class LaminaLoteRequestDTO {

    @NotEmpty(message = "El listado de laminas no puede estar vacio.")
    @Valid
    private List<LaminaRequestDTO> laminas;

    public List<LaminaRequestDTO> getLaminas() {
        return laminas;
    }

    public void setLaminas(List<LaminaRequestDTO> laminas) {
        this.laminas = laminas;
    }
}
