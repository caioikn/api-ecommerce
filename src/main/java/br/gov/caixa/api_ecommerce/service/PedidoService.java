package br.gov.caixa.api_ecommerce.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import br.gov.caixa.api_ecommerce.dto.PedidoRequest;
import br.gov.caixa.api_ecommerce.exception.EntidadeNaoEncontradaException;
import br.gov.caixa.api_ecommerce.exception.RegraNegocioException;
import br.gov.caixa.api_ecommerce.model.Cliente;
import br.gov.caixa.api_ecommerce.model.Pedido;
import br.gov.caixa.api_ecommerce.model.Produto;
import br.gov.caixa.api_ecommerce.repository.ClienteRepository;
import br.gov.caixa.api_ecommerce.repository.PedidoRepository;
import br.gov.caixa.api_ecommerce.repository.ProdutoRepository;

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
	
	public List<Pedido> listarTodos() {
		return pedidoRepository.findAll();
	}
	
	public Pedido buscarPorId(Long id) {
		return pedidoRepository.findById(id)
				.orElseThrow(() -> new EntidadeNaoEncontradaException("Pedido não encontrado."));
	}
	
	public Pedido salvar(PedidoRequest request) {
		Cliente cliente = clienteRepository.findById(request.clienteId())
				.orElseThrow(() -> new EntidadeNaoEncontradaException("Cliente não encontrado."));
		
		Produto produto = produtoRepository.findById(request.produtoId())
				.orElseThrow(() -> new EntidadeNaoEncontradaException("Produto não encontrado."));
		
		if (request.quantidade() > produto.getEstoque()) {
			throw new RegraNegocioException("Estoque insuficiente para este produto.");
		}
		
		produto.setEstoque(produto.getEstoque() - request.quantidade());
		produtoRepository.save(produto);
		
		Pedido pedido = new Pedido();
		
		pedido.setCliente(cliente);
		pedido.setProduto(produto);
		pedido.setQuantidade(request.quantidade());
		pedido.setValorTotal(produto.getPreco().multiply(BigDecimal.valueOf(request.quantidade())));
		
		return pedidoRepository.save(pedido);
	}
	
	public void excluir(Long id) {
		Pedido pedido = buscarPorId(id);
		pedidoRepository.delete(pedido);
	}
	
}
