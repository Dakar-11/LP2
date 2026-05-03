package upeu.edu.pe.peliculas.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.util.UUID;

public class DirectorDTOs {
    @Data
    public static class Request {
        @NotBlank @Size(max = 100) private String nombre;
        @Size(max = 100) private String nacionalidad;
        private Integer anyoNacimiento;
    }

    @Data
    public static class Response {
        private UUID id;
        private String nombre;
        private String nacionalidad;
        private Integer anyoNacimiento;
    }
}