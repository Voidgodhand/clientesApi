package br.com.cotiinformatica.controllers;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.cotiinformatica.dtos.AlterarClienteRequest;
import br.com.cotiinformatica.dtos.CadastrarClienteRequest;
import br.com.cotiinformatica.dtos.ClienteResponse;
import br.com.cotiinformatica.services.ClienteService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/v1/clientes")
@Tag(name = "Controle de clientes", 
	 description = "Serviços para gerenciamento de dados de clientes.")

public class ClienteController {

	@Autowired
	private ClienteService clienteService;
	
	@PostMapping("criar")
	public ResponseEntity<ClienteResponse> post(@RequestBody CadastrarClienteRequest request, HttpServletRequest http) {
		var response = clienteService.criarCliente(request);
		return ResponseEntity.ok(response);
	}

	@PutMapping("alterar")
	public ResponseEntity<ClienteResponse> put(@RequestBody AlterarClienteRequest request, HttpServletRequest http) {
		var response = clienteService.alterarCliente(request);
		return ResponseEntity.ok(response);
	}

	@DeleteMapping("excluir/{id}")
	public ResponseEntity<ClienteResponse> delete(@PathVariable UUID id, HttpServletRequest http) {
		var response = clienteService.excluirCliente(id);
		return ResponseEntity.ok(response);
	}

	@GetMapping("consultar")
	public ResponseEntity<List<ClienteResponse>> getAll(HttpServletRequest http) {
		var response = clienteService.consultarClientes();
		return ResponseEntity.ok(response);
	}

	@GetMapping("consultar_por_id/{id}")
	public ResponseEntity<ClienteResponse> getById(@PathVariable UUID id, HttpServletRequest http) {
		var response = clienteService.obterPorId(id);
		return ResponseEntity.ok(response);
	}
	
}
