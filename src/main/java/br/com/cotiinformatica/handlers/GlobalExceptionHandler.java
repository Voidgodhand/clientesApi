package br.com.cotiinformatica.handlers;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import br.com.cotiinformatica.exceptions.ClienteNaoEncontradoException;
import br.com.cotiinformatica.exceptions.CpfJaCadastradoException;

@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Object> handleValidationException(MethodArgumentNotValidException ex) {
		return buildResponse(ex.getMessage(), HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(CpfJaCadastradoException.class)
	public ResponseEntity<Object> handleCpfJaCadastradoException(CpfJaCadastradoException ex) {
		return buildResponse(ex.getMessage(), HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(ClienteNaoEncontradoException.class)
	public ResponseEntity<Object> handleCategoriaNaoEncontrada(ClienteNaoEncontradoException ex) {
		return buildResponse(ex.getMessage(), HttpStatus.NOT_FOUND);
	}
	
	private ResponseEntity<Object> buildResponse(String message, HttpStatus status) {
		Map<String, Object> body = new HashMap<>();
		body.put("timestamp", Instant.now());
		body.put("status", status.value());
		body.put("error", status.getReasonPhrase());
		body.put("message", message);

		return new ResponseEntity<>(body, status);
	}
}
