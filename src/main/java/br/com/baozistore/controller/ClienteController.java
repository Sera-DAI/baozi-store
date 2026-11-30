package br.com.baozistore.controller;

import br.com.baozistore.exception.RecursoNaoEncontradoException;
import br.com.baozistore.model.Cliente;
import br.com.baozistore.repository.ClienteRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteRepository repository;

    public ClienteController(ClienteRepository repository) {
        this.repository = repository;
    }

    /** POST /clientes - cria um cliente. */
    @PostMapping
    public ResponseEntity<Cliente> criar(@Valid @RequestBody Cliente cliente) {
        cliente.setId(null);
        if (cliente.getClienteDesde() == null) {
            cliente.setClienteDesde(LocalDate.now());
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(cliente));
    }

    /** GET /clientes - lista todos os clientes. */
    @GetMapping
    public List<Cliente> listarTodos() {
        return repository.findAll();
    }

    /** GET /clientes/{id} - consulta um cliente pelo ID. */
    @GetMapping("/{id}")
    public Cliente buscarPorId(@PathVariable Long id) {
        return buscar(id);
    }

    /** PUT /clientes/{id} - atualiza um cliente (opcional). */
    @PutMapping("/{id}")
    public Cliente atualizar(@PathVariable Long id, @Valid @RequestBody Cliente dados) {
        Cliente cliente = buscar(id);
        cliente.setNome(dados.getNome());
        if (dados.getClienteDesde() != null) {
            cliente.setClienteDesde(dados.getClienteDesde());
        }
        return repository.save(cliente);
    }

    /** DELETE /clientes/{id} - apaga um cliente. */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> apagar(@PathVariable Long id) {
        repository.delete(buscar(id));
        repository.flush();
        return ResponseEntity.noContent().build();
    }

    private Cliente buscar(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Cliente com id " + id + " nao encontrado"));
    }
}
