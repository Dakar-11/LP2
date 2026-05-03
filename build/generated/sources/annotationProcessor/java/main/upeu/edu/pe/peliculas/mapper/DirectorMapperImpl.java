package upeu.edu.pe.peliculas.mapper;

import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import upeu.edu.pe.peliculas.dto.DirectorDTOs;
import upeu.edu.pe.peliculas.entity.Director;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-25T17:26:09-0500",
    comments = "version: 1.5.5.Final, compiler: IncrementalProcessingEnvironment from gradle-language-java-9.4.1.jar, environment: Java 25.0.2 (Oracle Corporation)"
)
@Component
public class DirectorMapperImpl implements DirectorMapper {

    @Override
    public DirectorDTOs.Response toResponse(Director director) {
        if ( director == null ) {
            return null;
        }

        DirectorDTOs.Response response = new DirectorDTOs.Response();

        response.setId( director.getId() );
        response.setNombre( director.getNombre() );
        response.setNacionalidad( director.getNacionalidad() );
        response.setAnyoNacimiento( director.getAnyoNacimiento() );

        return response;
    }

    @Override
    public Director toEntity(DirectorDTOs.Request request) {
        if ( request == null ) {
            return null;
        }

        Director.DirectorBuilder director = Director.builder();

        director.nombre( request.getNombre() );
        director.nacionalidad( request.getNacionalidad() );
        director.anyoNacimiento( request.getAnyoNacimiento() );

        return director.build();
    }
}
