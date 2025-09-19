package br.com.cotiinformatica.repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import br.com.cotiinformatica.entities.Endereco;


@Repository
public interface EnderecoRepository extends JpaRepository<Endereco, UUID> {
	@Query("""
			SELECT e FROM Endereco e
			WHERE e.cliente.id = :cliente_id
			""")
	List<Endereco> findAllByClienteId(@Param("cliente_id") UUID cliente_id);
}