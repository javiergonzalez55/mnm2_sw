package br.edu.ifsc.fln.gestaoveiculos.repository;

import br.edu.ifsc.fln.gestaoveiculos.model.domain.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ClienteRepository extends JpaRepository<Cliente, Integer> {
    List<Cliente> findByNome(String nome);

    Optional<Cliente> findByNomeContaining(String nome);

    boolean existsByEmail(String email);

}
