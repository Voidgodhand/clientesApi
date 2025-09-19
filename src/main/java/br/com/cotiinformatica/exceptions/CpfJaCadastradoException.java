package br.com.cotiinformatica.exceptions;

@SuppressWarnings("serial")
public class CpfJaCadastradoException extends RuntimeException {

	/*
	 * Método para retornar a mensagem de erro
	 */
	@Override
	public String getMessage() {	
		return "O CPF informado já está cadastrado. Tente outro.";
	}
}
