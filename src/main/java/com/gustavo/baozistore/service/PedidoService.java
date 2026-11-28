package com.gustavo.baozistore.service;

import com.gustavo.baozistore.dto.PedidoRequestDTO;
import com.gustavo.baozistore.model.Cliente;
import com.gustavo.baozistore.model.Pedido;
import com.gustavo.baozistore.model.Produto;
import com.gustavo.baozistore.repository.ClienteRepository;
import com.gustavo.baozistore.repository.PedidoRepository;
import com.gustavo.baozistore.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final ProdutoRepository produtoRepository;

    public PedidoService(PedidoRepository pedidoRepository, ClienteRepository clienteRepository, ProdutoRepository produtoRepository) {
        this.pedidoRepository = pedidoRepository;
        this.clienteRepository = clienteRepository;
        this.produtoRepository = produtoRepository;
    }

    public Pedido registrarPedido(PedidoRequestDTO dto) {
        // Busca o cliente pelo ID
        Cliente cliente = clienteRepository.findById(dto.getClienteId())
                .orElseThrow(() -> new RuntimeException("Cliente nÃ£o encontrado com o ID: " + dto.getClienteId()));

        // Busca o produto pelo ID
        Produto produto = produtoRepository.findById(dto.getProdutoId())
                .orElseThrow(() -> new RuntimeException("Produto nÃ£o encontrado com o ID: " + dto.getProdutoId()));

        // Cria o pedido e vincula
        Pedido pedido = new Pedido();
        pedido.setCliente(cliente);
        pedido.setProduto(produto);
        pedido.setQuantidade(dto.getQuantidade());

        return pedidoRepository.save(pedido);
    }

    public List<Pedido> listarTodos() {
        return pedidoRepository.findAll();
    }

    public Optional<Pedido> buscarPorId(Long id) {
        return pedidoRepository.findById(id);
    }

    public void excluir(Long id) {
        pedidoRepository.deleteById(id);
    }
}
