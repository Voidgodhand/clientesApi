package br.com.cotiinformatica.dtos;

import java.time.LocalDate;
import java.util.UUID;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class AlterarClienteRequest {
	
	@NotNull(message = "Id é obrigatório.")
	private UUID id;
	
	@NotBlank(message = "Nome é obrigatório.")
	@Size(min = 8, max = 100, message = "Nome deve ter entre 8 e 100 caracteres.")
	private String nome;

	@NotBlank(message = "Email é obrigatório.")
	@Email(message = "Email inválido.")
	@Size(max = 50, message = "Email deve ter até 100 caracteres.")
	private String email;

	@NotBlank(message = "CPF é obrigatório.")
	@Pattern(
			regexp = "^[0-9]{11}$", 	
			message = "CPF deve ter exatamente 11 dígitos numéricos, sem pontos ou hífens."
		)
	private String cpf;
	
	@NotNull(message = "Data de nascimento é obrigatória.")
	private LocalDate dataNascimento;
	
	@NotNull(message = "Id do endereço é obrigatório.")
	private UUID endereco_id;
	
	@NotBlank(message = "O logradouro do endereço é obrigatório.")
	@Size(max = 100, message = "O logradouro do endereço deve ter até 100 caracteres.")
	private String logradouro;
	
	@NotBlank(message = "O complemento do endereço é obrigatório.")
	@Size(max = 100, message = "O complemento do endereço deve ter até 100 caracteres.")
	private String complemento;
	
	@NotBlank(message = "O número do endereço é obrigatório.")
	@Pattern(
			regexp = "^[0-9]{5}$", 	
			message = "O número do endereço deve ter até 5 dígitos numéricos."
		)
	private String numero;
	
	@NotBlank(message = "O bairro do endereço é obrigatório.")
	@Size(max = 50, message = "O bairro do endereço deve ter até 50 caracteres.")
	private String bairro;
	
	@NotBlank(message = "A cidade do endereço é obrigatório.")
	@Size(max = 50, message = "A cidade do endereço deve ter até 50 caracteres.")
	private String cidade;
	
	@NotBlank(message = "O estado do endereço é obrigatório.")
	@Size(max = 2, message = "O estado do endereço deve ter exatamente 2 caracteres.")
	private String uf;
	
	@NotBlank(message = "O CEP do endereço é obrigatório.")
	@Pattern(
			regexp = "^[0-9]{8}$", 	
			message = "O CEP do endereço deve ter exatamente 8 dígitos numéricos, sem hífens."
		)
	private String cep;
}
