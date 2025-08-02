package br.com.joaopmazzo.auditoria_mongodb.model.entity;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.Map;

@Document(collection = "audit_logs")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AuditLog {

    @Id
    private String id;
    private String entityId;
    private String author;
    private String operation;
    private Map<String, Object> editedValues;
    private LocalDateTime timestamp;

}