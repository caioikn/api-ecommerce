package br.gov.caixa.api_ecommerce.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.gov.caixa.api_ecommerce.dto.ProdutoRequest;
import br.gov.caixa.api_ecommerce.dto.ProdutoResponse;
import br.gov.caixa.api_ecommerce.model.Produto;
import br.gov.caixa.api_ecommerce.service.ProdutoService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {

	private final ProdutoService service;

	public ProdutoController(ProdutoService service) {
		this.service = service;
	}

	@GetMapping
	public List<ProdutoResponse> listar() {
		return service.listarTodos().stream()
				.map(p -> new ProdutoResponse(p.getId(), p.getNome(), p.getPreco(), p.getEstoque())).toList();
	}

	@GetMapping("/{id}")
	public ResponseEntity<ProdutoResponse> buscarPorId(@PathVariable Long id) {
		Produto produto = service.buscarPorId(id);
		ProdutoResponse response = new ProdutoResponse(produto.getId(), produto.getNome(), produto.getPreco(),
				produto.getEstoque());

		return ResponseEntity.ok(response);
	}

	@PostMapping
	public ResponseEntity<ProdutoResponse> criar(@Valid @RequestBody ProdutoRequest request) {
		Produto produto = service.salvar(request);
		ProdutoResponse response = new ProdutoResponse(produto.getId(), produto.getNome(), produto.getPreco(),
				produto.getEstoque());

		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	@PutMapping("/{id}")
	public ResponseEntity<ProdutoResponse> atualizar(@PathVariable Long id,
			@Valid @RequestBody ProdutoRequest request) {
		Produto atualizado = service.atualizar(id, request);
		ProdutoResponse response = new ProdutoResponse(atualizado.getId(), atualizado.getNome(), atualizado.getPreco(),
				atualizado.getEstoque());

		return ResponseEntity.ok(response);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> excluir(@PathVariable Long id) {
		service.excluir(id);
		return ResponseEntity.noContent().build();
	}

}
