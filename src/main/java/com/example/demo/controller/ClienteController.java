package com.example.demo.controller;

import com.example.demo.audit.ClienteAuditService;
import com.example.demo.domain.model.Cliente;
import com.example.demo.service.ClienteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService service;
    private final ClienteAuditService auditService;

    public ClienteController(ClienteService service, ClienteAuditService auditService) {
        this.service = service;
        this.auditService = auditService;
    }

    @PostMapping
    public ResponseEntity<Cliente> salvar(@RequestBody Cliente cliente) {
        return ResponseEntity.ok(service.salvar(cliente));
    }

    @GetMapping
    public ResponseEntity<List<Cliente>> listar() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cliente> buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cliente> atualizar(@PathVariable Long id, @RequestBody Cliente cliente) {
        return service.buscarPorId(id)
                .map(c -> {
                    cliente.setId(id);
                    return ResponseEntity.ok(service.salvar(cliente));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }

    // Endpoints de auditoria
    @GetMapping("/{id}/revisoes")
    public ResponseEntity<List<Number>> listarRevisoes(@PathVariable Long id) {
        return ResponseEntity.ok(auditService.listarRevisoes(id));
    }

    @GetMapping("/{id}/revisoes/{rev}")
    public ResponseEntity<Cliente> buscarRevisao(@PathVariable Long id, @PathVariable Number rev) {
        Cliente cliente = auditService.buscarRevisao(id, rev);
        return cliente != null ? ResponseEntity.ok(cliente) : ResponseEntity.notFound().build();
    }
}
