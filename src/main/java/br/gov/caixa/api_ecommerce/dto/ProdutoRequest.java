package br.gov.caixa.api_ecommerce.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record ProdutoRequest(

	@NotBlank(message = "Nome do produto é obrigatório.") 
	String nome, 
		
	String descricao,
		
	@NotNull(message = "Preço é obrigatório.") 
	@Positive(message = "Preço tem que ser maior que 0.")
	BigDecimal preco,
		
	@NotNull(message = "Quantidade em estoque é obrigatória.") 
	@Min(value = 0, message = "A quantidade em estoque não pode ser negativa.") 
	Integer estoque
	
) {}
