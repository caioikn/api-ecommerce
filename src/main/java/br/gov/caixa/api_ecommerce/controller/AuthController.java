package br.gov.caixa.api_ecommerce.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.gov.caixa.api_ecommerce.dto.LoginRequest;
import br.gov.caixa.api_ecommerce.dto.LoginResponse;
import br.gov.caixa.api_ecommerce.model.Cliente;
import br.gov.caixa.api_ecommerce.repository.ClienteRepository;
import br.gov.caixa.api_ecommerce.security.JwtUtil;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	private final ClienteRepository clienteRepository;
	private final JwtUtil jwtUtil;
	private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
	
	public AuthController(ClienteRepository clienteRepository, JwtUtil jwtUtil) {
		this.clienteRepository = clienteRepository;
		this.jwtUtil = jwtUtil;
	}
	
	@PostMapping("/login")
	public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
		Cliente cliente = clienteRepository.findByEmail(request.email())
				.orElseThrow(() -> new RuntimeException("E-mail ou senha inválidos."));
		
		if (!passwordEncoder.matches(request.senha(), cliente.getSenha())) {
			throw new RuntimeException("E-mail ou senha inválidos.");
		}
		
		String token = jwtUtil.gerarToken(cliente.getEmail());
		return ResponseEntity.ok(new LoginResponse(token));
	}
	
}
