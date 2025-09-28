package com.example.demo.audit;

import com.example.demo.domain.model.Cliente;
import jakarta.persistence.EntityManager;
import org.hibernate.envers.AuditReader;
import org.hibernate.envers.AuditReaderFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteAuditService {

    private final EntityManager entityManager;

    public ClienteAuditService(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public List<Number> listarRevisoes(Long clienteId) {
        AuditReader reader = AuditReaderFactory.get(entityManager);
        return reader.getRevisions(Cliente.class, clienteId);
    }

    public Cliente buscarRevisao(Long clienteId, Number revisao) {
        AuditReader reader = AuditReaderFactory.get(entityManager);
        return reader.find(Cliente.class, clienteId, revisao);
    }
}
