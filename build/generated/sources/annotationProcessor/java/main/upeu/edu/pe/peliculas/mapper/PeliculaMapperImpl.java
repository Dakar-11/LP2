package upeu.edu.pe.peliculas.mapper;

import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import upeu.edu.pe.peliculas.dto.PeliculaDTOs;
import upeu.edu.pe.peliculas.entity.Director;
import upeu.edu.pe.peliculas.entity.Pelicula;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-25T17:26:09-0500",
    comments = "version: 1.5.5.Final, compiler: IncrementalProcessingEnvironment from gradle-language-java-9.4.1.jar, environment: Java 25.0.2 (Oracle Corporation)"
)
@Component
public class PeliculaMapperImpl implements PeliculaMapper {

    @Override
    public PeliculaDTOs.Response toResponse(Pelicula pelicula) {
        if ( pelicula == null ) {
            return null;
        }

        PeliculaDTOs.Response response = new PeliculaDTOs.Response();

        response.setNombreDirector( peliculaDirectorNombre( pelicula ) );
        response.setGeneros( mapGeneros( pelicula.getPeliculaGeneros() ) );
        response.setId( pelicula.getId() );
        response.setTitulo( pelicula.getTitulo() );
        response.setSinopsis( pelicula.getSinopsis() );
        response.setAnyoEstreno( pelicula.getAnyoEstreno() );
        response.setDuracionMinutos( pelicula.getDuracionMinutos() );
        response.setClasificacion( pelicula.getClasificacion() );

        return response;
    }

    @Override
    public Pelicula toEntity(PeliculaDTOs.Request request) {
        if ( request == null ) {
            return null;
        }

        Pelicula.PeliculaBuilder pelicula = Pelicula.builder();

        pelicula.titulo( request.getTitulo() );
        pelicula.sinopsis( request.getSinopsis() );
        pelicula.anyoEstreno( request.getAnyoEstreno() );
        pelicula.duracionMinutos( request.getDuracionMinutos() );
        pelicula.clasificacion( request.getClasificacion() );

        return pelicula.build();
    }

    private String peliculaDirectorNombre(Pelicula pelicula) {
        if ( pelicula == null ) {
            return null;
        }
        Director director = pelicula.getDirector();
        if ( director == null ) {
            return null;
        }
        String nombre = director.getNombre();
        if ( nombre == null ) {
            return null;
        }
        return nombre;
    }
}
