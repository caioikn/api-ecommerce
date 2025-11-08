package br.gov.caixa.api_ecommerce.dto;

import jakarta.validation.constraints.NotNull;

public record PedidoRequest(
		
		@NotNull(message = "ID do cliente é obrigatório.")
		Long clienteId,
		
		@NotNull(message = "ID do produto é obrigatório.")
		Long produtoId,
		
		@NotNull(message = "Quantidade é obrigatória.")
		Integer quantidade
		
) {}
