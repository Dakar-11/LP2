package upeu.edu.pe.peliculas.mapper;

import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import upeu.edu.pe.peliculas.dto.GeneroDTOs;
import upeu.edu.pe.peliculas.entity.Genero;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-25T17:26:09-0500",
    comments = "version: 1.5.5.Final, compiler: IncrementalProcessingEnvironment from gradle-language-java-9.4.1.jar, environment: Java 25.0.2 (Oracle Corporation)"
)
@Component
public class GeneroMapperImpl implements GeneroMapper {

    @Override
    public GeneroDTOs.Response toResponse(Genero genero) {
        if ( genero == null ) {
            return null;
        }

        GeneroDTOs.Response response = new GeneroDTOs.Response();

        response.setId( genero.getId() );
        response.setNombre( genero.getNombre() );
        response.setDescripcion( genero.getDescripcion() );

        return response;
    }

    @Override
    public Genero toEntity(GeneroDTOs.Request request) {
        if ( request == null ) {
            return null;
        }

        Genero.GeneroBuilder genero = Genero.builder();

        genero.nombre( request.getNombre() );
        genero.descripcion( request.getDescripcion() );

        return genero.build();
    }
}
