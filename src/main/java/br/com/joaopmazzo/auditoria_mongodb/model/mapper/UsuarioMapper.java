package br.com.joaopmazzo.auditoria_mongodb.model.mapper;

import br.com.joaopmazzo.auditoria_mongodb.controller.request.UsuarioRequestDTO;
import br.com.joaopmazzo.auditoria_mongodb.controller.response.UsuarioResponseDTO;
import br.com.joaopmazzo.auditoria_mongodb.model.entity.UsuarioEntity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UsuarioMapper {

    UsuarioMapper INSTANCE = Mappers.getMapper(UsuarioMapper.class);

    UsuarioEntity toEntity(UsuarioRequestDTO usuarioRequestDTO);
    UsuarioResponseDTO toResponseDTO(UsuarioEntity usuarioEntity);

}
