package upeu.edu.pe.peliculas.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.util.List;
import java.util.UUID;

public class PeliculaDTOs {
    @Data
    public static class Request {
        @NotBlank @Size(max = 200) private String titulo;
        @Size(max = 1000) private String sinopsis;
        @NotNull private Integer anyoEstreno;
        @NotNull @Min(1) private Integer duracionMinutos;
        @Size(max = 10) private String clasificacion;
        @NotNull private UUID directorId;
    }

    @Data
    public static class RequestConGeneros extends Request {
        @NotNull @NotEmpty private List<UUID> generoIds;
    }

    @Data
    public static class Response {
        private UUID id;
        private String titulo;
        private String sinopsis;
        private Integer anyoEstreno;
        private Integer duracionMinutos;
        private String clasificacion;
        private String nombreDirector;
        private List<String> generos;
    }
}