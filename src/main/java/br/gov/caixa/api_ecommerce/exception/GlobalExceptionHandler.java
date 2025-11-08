package br.gov.caixa.api_ecommerce.exception;

import java.util.Objects;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Object> handleValidationErrors(MethodArgumentNotValidException ex) {
		String mensagem = Objects.requireNonNull(ex.getBindingResult().getFieldError().getDefaultMessage());
		return ResponseEntity.badRequest().body(MapaErro.mensagem(mensagem));
	}

	@ExceptionHandler(EntidadeNaoEncontradaException.class)
	public ResponseEntity<Object> handleNotFound(EntidadeNaoEncontradaException ex) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(MapaErro.mensagem(ex.getMessage()));
	}

	@ExceptionHandler(RegraNegocioException.class)
	public ResponseEntity<Object> handleBusinessError(RegraNegocioException ex) {
		return ResponseEntity.badRequest().body(MapaErro.mensagem(ex.getMessage()));
	}
	
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> handleUnexpected(Exception ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(MapaErro.mensagem("Erro interno no servidor."));
    }

	private record MapaErro(String mensagem) {
		static MapaErro mensagem(String msg) {
			return new MapaErro(msg);
		}
	}

}
