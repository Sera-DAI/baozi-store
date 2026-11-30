package br.com.baozistore.controller;

import br.com.baozistore.dto.PedidoRequest;
import br.com.baozistore.exception.RecursoNaoEncontradoException;
import br.com.baozistore.model.Cliente;
import br.com.baozistore.model.Pedido;
import br.com.baozistore.model.Produto;
import br.com.baozistore.repository.ClienteRepository;
import br.com.baozistore.repository.PedidoRepository;
import br.com.baozistore.repository.ProdutoRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final ProdutoRepository produtoRepository;

    public PedidoController(PedidoRepository pedidoRepository,
                            ClienteRepository clienteRepository,
                            ProdutoRepository produtoRepository) {
        this.pedidoRepository = pedidoRepository;
        this.clienteRepository = clienteRepository;
        this.produtoRepository = produtoRepository;
    }

    /** POST /pedidos - registra um pedido (cliente + produto + quantidade). */
    @PostMapping
    public ResponseEntity<Pedido> criar(@Valid @RequestBody PedidoRequest req) {
        Pedido pedido = new Pedido(buscarCliente(req.clienteId()), buscarProduto(req.produtoId()), req.quantidade());
        return ResponseEntity.status(HttpStatus.CREATED).body(pedidoRepository.save(pedido));
    }

    /** GET /pedidos - lista todos os pedidos. */
    @GetMapping
    public List<Pedido> listarTodos() {
        return pedidoRepository.findAll();
    }

    /** GET /pedidos/{id} - consulta um pedido pelo ID. */
    @GetMapping("/{id}")
    public Pedido buscarPorId(@PathVariable Long id) {
        return buscar(id);
    }

    /** PUT /pedidos/{id} - atualiza um pedido (opcional). */
    @PutMapping("/{id}")
    public Pedido atualizar(@PathVariable Long id, @Valid @RequestBody PedidoRequest req) {
        Pedido pedido = buscar(id);
        pedido.setCliente(buscarCliente(req.clienteId()));
        pedido.setProduto(buscarProduto(req.produtoId()));
        pedido.setQuantidade(req.quantidade());
        return pedidoRepository.save(pedido);
    }

    /** DELETE /pedidos/{id} - apaga um pedido. */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> apagar(@PathVariable Long id) {
        pedidoRepository.delete(buscar(id));
        return ResponseEntity.noContent().build();
    }

    private Pedido buscar(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Pedido com id " + id + " nao encontrado"));
    }

    private Cliente buscarCliente(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Cliente com id " + id + " nao encontrado"));
    }

    private Produto buscarProduto(Long id) {
        return produtoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Produto com id " + id + " nao encontrado"));
    }
}
