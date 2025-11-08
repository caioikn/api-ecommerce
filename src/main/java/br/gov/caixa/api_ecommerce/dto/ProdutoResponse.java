package br.gov.caixa.api_ecommerce.dto;

import java.math.BigDecimal;

public record ProdutoResponse(Long id, String nome, BigDecimal preco, Integer estoque) {
}
