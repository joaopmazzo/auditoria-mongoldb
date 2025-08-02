package br.com.joaopmazzo.auditoria_mongodb.controller;

import br.com.joaopmazzo.auditoria_mongodb.controller.request.UsuarioRequestDTO;
import br.com.joaopmazzo.auditoria_mongodb.controller.response.UsuarioResponseDTO;
import br.com.joaopmazzo.auditoria_mongodb.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    @GetMapping
    public ResponseEntity<List<UsuarioResponseDTO>> listarTodos() {
        log.info("UsuarioController.listarTodos > buscado usuários");
        return ResponseEntity.ok(usuarioService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponseDTO> buscarPorId(@PathVariable String id) {
        log.info("UsuarioController.buscarPorId > buscado usuário por pelo id {}", id);
        return ResponseEntity.ok(usuarioService.getById(id));
    }

    @PostMapping
    public ResponseEntity<UsuarioResponseDTO> criar(@RequestBody UsuarioRequestDTO usuario) throws URISyntaxException {
        log.info("UsuarioController.criar > criando novo usuário");
        UsuarioResponseDTO usuarioCriado = usuarioService.create(usuario);
        log.info("UsuarioController.criar > usuario criado com id {}", usuarioCriado.getId());
        return ResponseEntity.created(new URI("/usuarios/" + usuarioCriado.getId())).body(usuarioCriado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UsuarioResponseDTO> atualizar(@PathVariable String id, @RequestBody UsuarioRequestDTO usuario) {
        log.info("UsuarioController.atualizar > atualizando usuário de id {}", id);
        return ResponseEntity.ok(usuarioService.atualizar(id, usuario));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable String id) {
        log.info("UsuarioController.deletar > excluindo usuário de id {}", id);
        usuarioService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
