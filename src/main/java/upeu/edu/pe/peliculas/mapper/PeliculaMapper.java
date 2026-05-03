package upeu.edu.pe.peliculas.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import upeu.edu.pe.peliculas.dto.PeliculaDTOs;
import upeu.edu.pe.peliculas.entity.Pelicula;
import upeu.edu.pe.peliculas.entity.PeliculaGenero;

import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface PeliculaMapper {

    @Mapping(target = "nombreDirector", source = "director.nombre")
    @Mapping(target = "generos", source = "peliculaGeneros", qualifiedByName = "mapGeneros")
    PeliculaDTOs.Response toResponse(Pelicula pelicula);

    @Named("mapGeneros")
    default List<String> mapGeneros(List<PeliculaGenero> peliculaGeneros) {
        if (peliculaGeneros == null) return null;
        return peliculaGeneros.stream()
                .map(pg -> pg.getGenero().getNombre())
                .collect(Collectors.toList());
    }

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "director", ignore = true)
    @Mapping(target = "peliculaGeneros", ignore = true)
    Pelicula toEntity(PeliculaDTOs.Request request);
}