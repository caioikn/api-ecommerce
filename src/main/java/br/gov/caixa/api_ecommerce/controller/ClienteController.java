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

import br.gov.caixa.api_ecommerce.dto.ClienteRequest;
import br.gov.caixa.api_ecommerce.dto.ClienteResponse;
import br.gov.caixa.api_ecommerce.model.Cliente;
import br.gov.caixa.api_ecommerce.service.ClienteService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

	private final ClienteService service;

	public ClienteController(ClienteService service) {
		this.service = service;
	}

	@GetMapping
	public List<ClienteResponse> listar() {
		return service.listarTodos().stream()
				.map(c -> new ClienteResponse(c.getId(), c.getNome(), c.getEmail(), c.getCpf())).toList();
	}

	@GetMapping("/{id}")
	public ResponseEntity<ClienteResponse> buscarPorId(@PathVariable Long id) {
		Cliente cliente = service.buscarPorId(id);
		ClienteResponse response = new ClienteResponse(cliente.getId(), cliente.getNome(), cliente.getEmail(),
				cliente.getCpf());

		return ResponseEntity.ok(response);
	}

	@PostMapping
	public ResponseEntity<ClienteResponse> criar(@Valid @RequestBody ClienteRequest request) {
		Cliente cliente = service.salvar(request);
		ClienteResponse response = new ClienteResponse(cliente.getId(), cliente.getNome(), cliente.getEmail(),
				cliente.getCpf());

		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	@PutMapping("/{id}")
	public ResponseEntity<ClienteResponse> atualizar(@PathVariable Long id,
			@Valid @RequestBody ClienteRequest request) {
		Cliente atualizado = service.atualizar(id, request);
		ClienteResponse response = new ClienteResponse(atualizado.getId(), atualizado.getNome(), atualizado.getEmail(),
				atualizado.getCpf());

		return ResponseEntity.ok(response);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> excluir(@PathVariable Long id) {
		service.excluir(id);
		return ResponseEntity.noContent().build();
	}

}
