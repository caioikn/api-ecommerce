package br.gov.caixa.api_ecommerce.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record ClienteRequest(

	@NotBlank(message = "Nome é obrigatório.") 
	String nome,

	@NotBlank(message = "E-mail é obrigatório.") 
	@Email(message = "E-mail inválido.") 
	String email,

	@NotBlank(message = "CPF é obrigatório.") 
	@Pattern(regexp = "\\d{11}", message = "O CPF deve conter 11 dígitos numéricos.") 
	String cpf,
	
	@NotBlank(message = "Senha é obrigatória.")
	@Size(min = 6, message = "A senha deve ter pelo menos 6 caracteres.")
	String senha

) {}
