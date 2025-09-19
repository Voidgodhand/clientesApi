package br.com.cotiinformatica.dtos;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import br.com.cotiinformatica.entities.Endereco;
import lombok.Data;

@Data
public class ClienteResponse {

	private UUID id;
	private String nome;
	private String email;
	private String cpf;
	private LocalDate dataNascimento;
	private List<Endereco> enderecos;
	
	public ClienteResponse(UUID id, String nome, String email, String cpf, LocalDate dataNascimento,
			List<Endereco> enderecos) {
		super();
		this.id = id;
		this.nome = nome;
		this.email = email;
		this.cpf = cpf;
		this.dataNascimento = dataNascimento;
		this.enderecos = enderecos;
	}
	
}
