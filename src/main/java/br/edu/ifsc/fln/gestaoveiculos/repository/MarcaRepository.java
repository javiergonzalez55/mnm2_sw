package br.edu.ifsc.fln.gestaoveiculos.repository;

import br.edu.ifsc.fln.gestaoveiculos.model.domain.Marca;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MarcaRepository extends JpaRepository<Marca, Integer> {
}
