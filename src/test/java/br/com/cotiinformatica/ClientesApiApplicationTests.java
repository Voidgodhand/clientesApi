package br.com.cotiinformatica;

import static org.junit.jupiter.api.Assertions.fail;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.ZoneId;
import java.util.UUID;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.javafaker.Faker;

import br.com.cotiinformatica.dtos.AlterarClienteRequest;
import br.com.cotiinformatica.dtos.CadastrarClienteRequest;
import br.com.cotiinformatica.dtos.ClienteResponse;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@AutoConfigureMockMvc
class ClientesApiApplicationTests {

	@Autowired MockMvc mockMvc;
	@Autowired ObjectMapper objectMapper;
	
	//Atributos para armazenar os dados do cliente cadastrado
	private static UUID id;
	private static UUID endereco_id;

	@Test
	@Order(1)
	@DisplayName("Deve criar um cliente com sucesso.")
	void deveCriarClienteComSucesso() {
		try {
			
			var faker = new Faker();
			
			//Arrange (preparar os dados do teste)
			var request = new CadastrarClienteRequest();
			request.setNome(faker.name().fullName()); //gerando um nome completo
			request.setEmail(faker.internet().emailAddress()); //gerando um endereço de email
			request.setCpf(faker.numerify("###########")); //gerando um CPF
			request.setDataNascimento(faker.date()
				    .birthday()
				    .toInstant()
				    .atZone(ZoneId.systemDefault())
				    .toLocalDate());
			request.setLogradouro(faker.address().streetName());
			request.setComplemento(faker.address().secondaryAddress());
			request.setNumero(faker.address().buildingNumber());
			request.setBairro(faker.address().lastName());
			request.setCidade(faker.address().city());
			request.setUf(faker.address().stateAbbr());
			request.setCep(faker.numerify("########"));
			
			
			//Act (executar a ação que será testada)
			var result = mockMvc.perform(post("/api/v1/clientes/criar") //ENDPOINT da API
							.contentType("application/json") //configurando o envio como JSON
							.content(objectMapper.writeValueAsString(request))); //serializando os dados em json
			
			//Assert (verificar os resultados obtidos)
			result.andExpect(status().isOk());
			
			var response = result.andReturn().getResponse();
			
			//armazenar os dados do cliente e endereço
			var clienteResponse = objectMapper.readValue(
			        response.getContentAsString(), 
			        ClienteResponse.class
			);

			// Guardar em duas variáveis: id e endereco_id
			id = clienteResponse.getId();
			endereco_id = clienteResponse.getEnderecos().get(0).getId();
		}
		catch(Exception e) {
			fail("Erro: " + e.getMessage());
		}
	}

	@Test
	@Order(2)
	@DisplayName("Deve alterar um cliente com sucesso.")
	void deveAlterarClienteComSucesso() {
		try {
			
			var faker = new Faker();
			
			//Arrange (preparar os dados do teste)
			var request = new AlterarClienteRequest();
			request.setId(id);
			request.setNome(faker.name().fullName()); //gerando um nome completo
			request.setEmail(faker.internet().emailAddress()); //gerando um endereço de email
			request.setCpf(faker.numerify("###########")); //gerando um CPF
			request.setDataNascimento(faker.date()
				    .birthday()
				    .toInstant()
				    .atZone(ZoneId.systemDefault())
				    .toLocalDate());
			request.setEndereco_id(endereco_id);
			request.setLogradouro(faker.address().streetName());
			request.setComplemento(faker.address().secondaryAddress());
			request.setNumero(faker.address().buildingNumber());
			request.setBairro(faker.address().lastName());
			request.setCidade(faker.address().city());
			request.setUf(faker.address().stateAbbr());
			request.setCep(faker.numerify("########"));
			
			
			//Act (executar a ação que será testada)
			var result = mockMvc.perform(put("/api/v1/clientes/alterar") //ENDPOINT da API
							.contentType("application/json") //configurando o envio como JSON
							.content(objectMapper.writeValueAsString(request))); //serializando os dados em json
			
			//Assert (verificar os resultados obtidos)
			result.andExpect(status().isOk());
			
		}
		catch(Exception e) {
			fail("Erro: " + e.getMessage());
		}
	}
	
	@Test
	@Order(3)
	@DisplayName("Deve retornar um cliente com um id específico.")
	void deveObterClientePorIdComSucesso() {
		try {
			var result = mockMvc.perform(get("/api/v1/clientes/consultar_por_id/" + id)); //ENDPOINT da API
			result.andExpect(status().isOk());
		}
		catch(Exception e) {
			fail("Erro: " + e.getMessage());
		}
	}

	@Test
	@Order(4)
	@DisplayName("Deve excluir um cliente com sucesso.")
	void deveExcluirClienteComSucesso() {
		try {
			var result = mockMvc.perform(delete("/api/v1/clientes/excluir/" + id)); //ENDPOINT da API
			result.andExpect(status().isOk());
		}
		catch(Exception e) {
			fail("Erro: " + e.getMessage());
		}
	}

	@Test
	@Order(5)
	@DisplayName("Deve listar todos os clientes após as operações de cadastro, alteração, pesquisar cliente por id e exclusão.")
	void deveConsultarClientesComSucesso() {
		try {
			var result = mockMvc.perform(get("/api/v1/clientes/consultar")); //ENDPOINT da API
			result.andExpect(status().isOk());
		}
		catch(Exception e) {
			fail("Erro: " + e.getMessage());
		}
	}

}
