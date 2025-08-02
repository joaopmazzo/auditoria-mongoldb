package br.com.joaopmazzo.auditoria_mongodb.model.entity;

import br.com.joaopmazzo.auditoria_mongodb.model.Endereco;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Document(collection = "usuarios")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UsuarioEntity {

    @Id
    private String id;
    private String nome;
    private String email;
    private LocalDate dataNascimento;
    private String telefone;

    private LocalDateTime dataCriacao;

    private Endereco endereco;

}
