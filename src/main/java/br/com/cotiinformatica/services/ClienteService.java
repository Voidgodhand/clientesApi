package br.com.cotiinformatica.services;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.cotiinformatica.components.RabbitMQProducerComponent;
import br.com.cotiinformatica.dtos.AlterarClienteRequest;
import br.com.cotiinformatica.dtos.CadastrarClienteRequest;
import br.com.cotiinformatica.dtos.ClienteResponse;
import br.com.cotiinformatica.entities.Cliente;
import br.com.cotiinformatica.entities.Endereco;
import br.com.cotiinformatica.exceptions.ClienteNaoEncontradoException;
import br.com.cotiinformatica.exceptions.CpfJaCadastradoException;
import br.com.cotiinformatica.repositories.ClienteRepository;
import br.com.cotiinformatica.repositories.EnderecoRepository;


@Service
public class ClienteService {
	
	@Autowired
	private ClienteRepository clienteRepository;
	@Autowired
	private EnderecoRepository enderecoRepository;
	@Autowired
	private RabbitMQProducerComponent rabbitMQProducerComponent;

	public ClienteResponse criarCliente(CadastrarClienteRequest request) {
		
		if (clienteRepository.existsByCpf(request.getCpf())) {
			throw new CpfJaCadastradoException();
		}
		
		// Criando um objeto da entidade
		var cliente = new Cliente();
		var endereco = new Endereco();

		// Capturar os dados do cliente e do endereço
		cliente.setNome(request.getNome());
		cliente.setEmail(request.getEmail());
		cliente.setCpf(request.getCpf());
		cliente.setDataNascimento(request.getDataNascimento());
		endereco.setLogradouro(request.getLogradouro());
		endereco.setComplemento(request.getComplemento());
		endereco.setNumero(request.getNumero());
		endereco.setBairro(request.getBairro());
		endereco.setCidade(request.getCidade());
		endereco.setUf(request.getUf());
		endereco.setCep(request.getCep());
		endereco.setCliente(cliente);
		
		// Salvar no banco de dados
		clienteRepository.save(cliente);
		enderecoRepository.save(endereco);

		//enviando os dados do cliente cadastrado para a fila
		rabbitMQProducerComponent.send(toResponse(cliente));
		
		// Retornar os dados da resposta
		return toResponse(cliente);
	}
	
	public ClienteResponse alterarCliente(AlterarClienteRequest request) {
		var cpf_bd = clienteRepository.findById(request.getId()).get().getCpf();
		if (clienteRepository.existsByCpf(request.getCpf()) && !request.getCpf().equals(cpf_bd)){
			throw new CpfJaCadastradoException();
		}
		
		if (!clienteRepository.existsById(request.getId())) {
			throw new ClienteNaoEncontradoException();
		}
		
		// Buscando o cliente e o endereço já existentes no banco de dados
		//var cliente = clienteRepository.findById(request.getId()).get();
		var cliente = new Cliente();
		var endereco = new Endereco();
		// Capturar os dados do cliente e do endereço
		cliente.setId(request.getId());
		cliente.setNome(request.getNome());
		cliente.setEmail(request.getEmail());
		cliente.setCpf(request.getCpf());
		cliente.setDataNascimento(request.getDataNascimento());
		if(enderecoRepository.existsById(request.getEndereco_id()))
		{
			//endereco = enderecoRepository.findById(request.getEndereco_id()).get();
			endereco.setId(request.getEndereco_id());
		}
		endereco.setLogradouro(request.getLogradouro());
		endereco.setComplemento(request.getComplemento());
		endereco.setNumero(request.getNumero());
		endereco.setBairro(request.getBairro());
		endereco.setCidade(request.getCidade());
		endereco.setUf(request.getUf());
		endereco.setCep(request.getCep());
		endereco.setCliente(cliente);
		
		// Salvar no banco de dados
		clienteRepository.save(cliente);
		enderecoRepository.save(endereco);

		var email_bd = clienteRepository.findById(request.getId()).get().getEmail();
		if(!request.getEmail().equals(email_bd))
		{
			rabbitMQProducerComponent.send(toResponse(cliente));
		}
		
		// Retornar os dados da resposta
		return toResponse(cliente);
	}
	
	public ClienteResponse excluirCliente(UUID id) {

		// Verificar se o cliente não existe no banco de dados
		if (!clienteRepository.existsById(id)) {
			throw new ClienteNaoEncontradoException();
		}

		// Buscando o cliente já existente no banco de dados
		var cliente = clienteRepository.findById(id).get();
		List<Endereco> enderecos = new ArrayList<>();
		enderecos = enderecoRepository.findAllByClienteId(cliente.getId());
		cliente.setEnderecos(enderecos);
		// Excluir no banco de dados
		clienteRepository.delete(cliente);

		for (var item:enderecos)
		{
			item.setCliente(null);
		}
		
		// Retornar os dados da resposta
		return new ClienteResponse(cliente.getId(), cliente.getNome(), cliente.getEmail(),
				cliente.getCpf(), cliente.getDataNascimento(), enderecos);
	}

	public List<ClienteResponse> consultarClientes() {

		// Consultando os clientes cadastrados
		var clientes = clienteRepository.findAll();
		List<Endereco> enderecos = new ArrayList<>();
		
		// Criando uma lista de clientes
		var response = new ArrayList<ClienteResponse>();
		for (var item : clientes) 
		{
			for(var item_end: enderecos)
			{
				item_end.setCliente(null);
			}
			response.add(toResponse(item));
		}

		// Retorno os dados obtidos
		return response;

	}

	public ClienteResponse obterPorId(UUID id) {

		// Verificar se o cliente não existe no banco de dados
		if (!clienteRepository.existsById(id)) {
			throw new ClienteNaoEncontradoException();
		}

		// Buscando o cliente já existente no banco de dados
		var cliente = clienteRepository.findById(id).get();

		// Retornar os dados da resposta
		return toResponse(cliente);
	}
	
	private ClienteResponse toResponse(Cliente cliente) {
		List<Endereco> enderecos = new ArrayList<>();
		enderecos = enderecoRepository.findAllByClienteId(cliente.getId());
		for (var item:enderecos)
		{
			item.setCliente(null);
		}
		return new ClienteResponse(cliente.getId(), cliente.getNome(), cliente.getEmail(),
				cliente.getCpf(), cliente.getDataNascimento(), enderecos);
	}
}
