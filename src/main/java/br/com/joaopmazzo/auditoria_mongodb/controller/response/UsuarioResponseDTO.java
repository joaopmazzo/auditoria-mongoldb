package br.com.joaopmazzo.auditoria_mongodb.controller.response;

import br.com.joaopmazzo.auditoria_mongodb.model.Endereco;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UsuarioResponseDTO {

    private String id;
    private String nome;
    private String email;
    private LocalDate dataNascimento;
    private String telefone;
    private LocalDateTime dataCriacao;
    private Endereco endereco;

}
