package br.gov.caixa.api_ecommerce.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PedidoResponse(
		
		Long id,
		String nomeCliente,
		String nomeProduto,
		Integer quantidade,
		BigDecimal valorTotal,
		LocalDateTime dataPedido
		
) {}
