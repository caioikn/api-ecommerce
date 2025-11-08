package br.gov.caixa.api_ecommerce.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.gov.caixa.api_ecommerce.dto.ProdutoRequest;
import br.gov.caixa.api_ecommerce.model.Produto;
import br.gov.caixa.api_ecommerce.repository.ProdutoRepository;

@Service
public class ProdutoService {

	private final ProdutoRepository repository;

	public ProdutoService(ProdutoRepository repository) {
		this.repository = repository;
	}

	public List<Produto> listarTodos() {
		return repository.findAll();
	}

	public Produto buscarPorId(Long id) {
		return repository.findById(id).orElseThrow(() -> new RuntimeException("Produto não encontrado."));
	}

	public Produto salvar(ProdutoRequest request) {
		Produto produto = new Produto();

		produto.setNome(request.nome());
		produto.setPreco(request.preco());
		produto.setEstoque(request.estoque());

		return repository.save(produto);
	}

	public Produto atualizar(Long id, ProdutoRequest request) {
		Produto existente = buscarPorId(id);

		existente.setNome(request.nome());
		existente.setPreco(request.preco());
		existente.setEstoque(request.estoque());

		return repository.save(existente);
	}

	public void excluir(Long id) {
		Produto existente = buscarPorId(id);
		repository.delete(existente);
	}

}
