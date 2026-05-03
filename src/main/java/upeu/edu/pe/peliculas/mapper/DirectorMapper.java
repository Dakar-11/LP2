package upeu.edu.pe.peliculas.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import upeu.edu.pe.peliculas.dto.DirectorDTOs;
import upeu.edu.pe.peliculas.entity.Director;

@Mapper(componentModel = "spring")
public interface DirectorMapper {

    DirectorDTOs.Response toResponse(Director director);

    @Mapping(target = "id", ignore = true)
    Director toEntity(DirectorDTOs.Request request);
}