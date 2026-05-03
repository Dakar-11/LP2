package upeu.edu.pe.peliculas.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import upeu.edu.pe.peliculas.dto.GeneroDTOs;
import upeu.edu.pe.peliculas.entity.Genero;

@Mapper(componentModel = "spring")
public interface GeneroMapper {

    GeneroDTOs.Response toResponse(Genero genero);

    @Mapping(target = "id", ignore = true)
    Genero toEntity(GeneroDTOs.Request request);
}