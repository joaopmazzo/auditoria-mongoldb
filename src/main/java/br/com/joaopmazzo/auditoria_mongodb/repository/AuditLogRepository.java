package br.com.joaopmazzo.auditoria_mongodb.repository;

import br.com.joaopmazzo.auditoria_mongodb.model.entity.AuditLog;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuditLogRepository extends MongoRepository<AuditLog, String> {
}
