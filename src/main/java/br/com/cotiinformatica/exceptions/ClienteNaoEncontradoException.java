package br.com.cotiinformatica.exceptions;

public class ClienteNaoEncontradoException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	/*
	 * Sobrescrita de método (override)
	 * A subclasse (classe filha) herda modifica o método da superclasse (classe pai)
	 */
	@Override
	public String getMessage() {	
		return "Cliente não encontrado. Verifique o ID informado.";
	}
}