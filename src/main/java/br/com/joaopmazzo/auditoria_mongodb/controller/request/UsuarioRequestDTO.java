package br.com.joaopmazzo.auditoria_mongodb.controller.request;

import br.com.joaopmazzo.auditoria_mongodb.model.Endereco;

import java.time.LocalDate;

public record UsuarioRequestDTO (
        String nome,
        String email,
        LocalDate dataNascimento,
        String telefone,
        Endereco endereco
) {}
