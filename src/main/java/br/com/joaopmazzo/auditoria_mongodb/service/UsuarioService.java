package br.com.joaopmazzo.auditoria_mongodb.service;

import br.com.joaopmazzo.auditoria_mongodb.controller.request.UsuarioRequestDTO;
import br.com.joaopmazzo.auditoria_mongodb.controller.response.UsuarioResponseDTO;
import br.com.joaopmazzo.auditoria_mongodb.model.entity.UsuarioEntity;
import br.com.joaopmazzo.auditoria_mongodb.model.mapper.UsuarioMapper;
import br.com.joaopmazzo.auditoria_mongodb.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    @Transactional
    public UsuarioResponseDTO create(UsuarioRequestDTO usuario) {
        UsuarioEntity usuarioToCreate = UsuarioMapper.INSTANCE.toEntity(usuario);
        usuarioToCreate.setDataCriacao(LocalDateTime.now());
        UsuarioEntity createdUsuario = usuarioRepository.save(usuarioToCreate);
        return UsuarioMapper.INSTANCE.toResponseDTO(createdUsuario);
    }

    public List<UsuarioResponseDTO> getAll() {
        List<UsuarioEntity> usuarios = usuarioRepository.findAll();
        return usuarios
                .stream()
                .map(UsuarioMapper.INSTANCE::toResponseDTO)
                .collect(Collectors.toList());
    }

    public UsuarioResponseDTO getById(String id) {
        UsuarioEntity usuario = getByIdIfExists(id);
        return UsuarioMapper.INSTANCE.toResponseDTO(usuario);
    }

    public UsuarioResponseDTO atualizar(String id, UsuarioRequestDTO usuario) {
        getByIdIfExists(id);

        UsuarioEntity usuarioToUpdate = UsuarioMapper.INSTANCE.toEntity(usuario);
        usuarioToUpdate.setId(id);

        UsuarioEntity updatedUsuario = usuarioRepository.save(usuarioToUpdate);
        return UsuarioMapper.INSTANCE.toResponseDTO(updatedUsuario);
    }

    @Transactional
    public void delete(String id) {
        UsuarioEntity usuario = getByIdIfExists(id);
        usuarioRepository.delete(usuario);
    }

    private UsuarioEntity getByIdIfExists(String id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado com o ID: " + id));
    }

}
