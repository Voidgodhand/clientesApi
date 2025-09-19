package br.com.cotiinformatica.repositories;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import br.com.cotiinformatica.entities.Cliente;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, UUID> {

	@Query("""
			SELECT COUNT(c) > 0
			FROM Cliente c
			WHERE c.cpf = :cpf
			""")
	Boolean existsByCpf(@Param("cpf") String cpf);
}