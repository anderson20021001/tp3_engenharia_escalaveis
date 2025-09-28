package com.example.demo;

import com.example.demo.audit.ClienteAuditService;
import com.example.demo.domain.model.Cliente;
import com.example.demo.domain.repository.ClienteRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@Import(ClienteAuditService.class)
class ClienteAuditServiceTest {

    @Autowired
    private ClienteRepository repository;

    @Autowired
    private ClienteAuditService auditService;

    @Test
    void deveRegistrarRevisoesDeCliente() {
        // Criar cliente
        Cliente cliente = new Cliente();
        cliente.setNome("Maria");
        cliente.setEmail("maria@email.com");
        cliente.setTelefone("88888-7777");
        cliente = repository.save(cliente);

        // Atualizar cliente
        cliente.setNome("Maria Souza");
        repository.save(cliente);

        // Buscar revisões
        List<Number> revisoes = auditService.listarRevisoes(cliente.getId());

        assertThat(revisoes).hasSize(2);

        // Buscar cliente na primeira revisão
        Cliente revisao1 = auditService.buscarRevisao(cliente.getId(), revisoes.get(0));
        assertThat(revisao1.getNome()).isEqualTo("Maria");

        // Buscar cliente na segunda revisão
        Cliente revisao2 = auditService.buscarRevisao(cliente.getId(), revisoes.get(1));
        assertThat(revisao2.getNome()).isEqualTo("Maria Souza");
    }
}
