package br.gov.caixa.api_ecommerce.service;

import java.util.List;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import br.gov.caixa.api_ecommerce.dto.ClienteRequest;
import br.gov.caixa.api_ecommerce.model.Cliente;
import br.gov.caixa.api_ecommerce.repository.ClienteRepository;

@Service
public class ClienteService {

	private final ClienteRepository repository;
	private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

	public ClienteService(ClienteRepository repository) {
		this.repository = repository;
	}

	public List<Cliente> listarTodos() {
		return repository.findAll();
	}

	public Cliente buscarPorId(Long id) {
		return repository.findById(id).orElseThrow(() -> new RuntimeException("Cliente não encontrado."));
	}

	public Cliente salvar(ClienteRequest request) {
		Cliente cliente = new Cliente();

		cliente.setNome(request.nome());
		cliente.setEmail(request.email());
		cliente.setCpf(request.cpf());
		cliente.setSenha(passwordEncoder.encode(request.senha()));

		return repository.save(cliente);
	}

	public Cliente atualizar(Long id, ClienteRequest request) {
		Cliente existente = buscarPorId(id);

		existente.setNome(request.nome());
		existente.setEmail(request.email());
		existente.setCpf(request.cpf());
		existente.setSenha(passwordEncoder.encode(request.senha()));

		return repository.save(existente);
	}

	public void excluir(Long id) {
		Cliente existente = buscarPorId(id);
		repository.delete(existente);
	}

}
