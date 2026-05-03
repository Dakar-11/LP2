package upeu.edu.pe.peliculas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import java.util.UUID;

public class GeneroDTOs {

    @Data
    public static class Request {
        @NotBlank
        @Size(max = 50)
        private String nombre;

        @Size(max = 300)
        private String descripcion;
    }

    @Data
    public static class Response {
        private UUID id;
        private String nombre;
        private String descripcion;
    }
}