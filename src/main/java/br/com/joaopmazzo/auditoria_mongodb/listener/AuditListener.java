package br.com.joaopmazzo.auditoria_mongodb.listener;

import br.com.joaopmazzo.auditoria_mongodb.model.entity.AuditLog;
import br.com.joaopmazzo.auditoria_mongodb.model.entity.UsuarioEntity;
import br.com.joaopmazzo.auditoria_mongodb.repository.AuditLogRepository;
import br.com.joaopmazzo.auditoria_mongodb.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.mongodb.core.convert.MongoConverter;
import org.springframework.data.mongodb.core.mapping.event.*;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Map;

@Component
@RequiredArgsConstructor
@SuppressWarnings("unchecked")
public class AuditListener extends AbstractMongoEventListener<UsuarioEntity> {

    private final AuditLogRepository auditLogRepository;
    private final UsuarioRepository usuarioRepository;
    private final MongoConverter mongoConverter;

    private Map<String, Object> deletedDocument;
    private Map<String, Object> beforeUpdateDocument;

    @Override
    public void onBeforeSave(BeforeSaveEvent<UsuarioEntity> event) {
        Object id = event.getDocument().get("_id");
        if (id != null) {
            UsuarioEntity oldEntity = usuarioRepository.findById(id.toString()).orElse(null);
            beforeUpdateDocument = oldEntity != null
                    ? (Map<String, Object>) mongoConverter.convertToMongoType(oldEntity)
                    : null;
        } else {
            beforeUpdateDocument = null;
        }
    }

    @Override
    public void onAfterSave(AfterSaveEvent<UsuarioEntity> event) {
        boolean isInsert = beforeUpdateDocument == null;
        Map<String, Object> newValues = event.getDocument();
        Map<String, Object> oldValues = beforeUpdateDocument;

        Map<String, Object> changedFields = isInsert ? newValues : getChangedFields(oldValues, newValues);

        AuditLog log = AuditLog.builder()
                .entityId(event.getSource().getId())
                .author("joaopmazzo")
                .operation(isInsert ? "INSERT" : "UPDATE")
                .editedValues(changedFields)
                .timestamp(LocalDateTime.now())
                .build();
        auditLogRepository.save(log);
        beforeUpdateDocument = null;
    }


    @Override
    public void onBeforeDelete(BeforeDeleteEvent<UsuarioEntity> event) {
        Object id = event.getDocument().get("_id");
        UsuarioEntity oldEntity = usuarioRepository.findById(id.toString()).orElse(null);
        deletedDocument = oldEntity != null
                ? (Map<String, Object>) mongoConverter.convertToMongoType(oldEntity)
                : event.getDocument();
    }

    @Override
    public void onAfterDelete(AfterDeleteEvent<UsuarioEntity> event) {
        AuditLog log = AuditLog.builder()
                .author("joaopmazzo")
                .operation("DELETE")
                .editedValues(deletedDocument)
                .timestamp(LocalDateTime.now())
                .build();
        auditLogRepository.save(log);
        deletedDocument = null;
    }

    private Map<String, Object> getChangedFields(Map<String, Object> oldValues, Map<String, Object> newValues) {
        Map<String, Object> changed = new java.util.HashMap<>();
        if (oldValues == null || newValues == null) return changed;
        for (String key : newValues.keySet()) {
            Object oldVal = oldValues.get(key);
            Object newVal = newValues.get(key);
            if ((oldVal == null && newVal != null) || (oldVal != null && !oldVal.equals(newVal))) {
                changed.put(key, newVal);
            }
        }
        return changed;
    }

}