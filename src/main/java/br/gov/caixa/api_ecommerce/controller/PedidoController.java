package br.gov.caixa.api_ecommerce.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.gov.caixa.api_ecommerce.dto.PedidoRequest;
import br.gov.caixa.api_ecommerce.dto.PedidoResponse;
import br.gov.caixa.api_ecommerce.model.Pedido;
import br.gov.caixa.api_ecommerce.service.PedidoService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

	private final PedidoService service;

	public PedidoController(PedidoService service) {
		this.service = service;
	}

	@GetMapping
	public List<PedidoResponse> listar() {
		return service.listarTodos().stream().map(p -> new PedidoResponse(p.getId(), p.getCliente().getNome(),
				p.getProduto().getNome(), p.getQuantidade(), p.getValorTotal(), p.getDataPedido())).toList();
	}

	@GetMapping("/{id}")
	public ResponseEntity<PedidoResponse> buscarPorId(@PathVariable Long id) {
		Pedido pedido = service.buscarPorId(id);
		PedidoResponse response = new PedidoResponse(
				pedido.getId(),
				pedido.getCliente().getNome(),
				pedido.getProduto().getNome(),
				pedido.getQuantidade(),
				pedido.getValorTotal(),
				pedido.getDataPedido()
		);
		
		return ResponseEntity.ok(response);
	}

	@PostMapping
	public ResponseEntity<PedidoResponse> criar(@Valid @RequestBody PedidoRequest request) {
		Pedido criado = service.salvar(request);
		PedidoResponse response = new PedidoResponse(
				criado.getId(),
				criado.getCliente().getNome(),
				criado.getProduto().getNome(),
				criado.getQuantidade(),
				criado.getValorTotal(),
				criado.getDataPedido()
		);
		
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> excluir(@PathVariable Long id) {
		service.excluir(id);
		return ResponseEntity.noContent().build();
	}

}
