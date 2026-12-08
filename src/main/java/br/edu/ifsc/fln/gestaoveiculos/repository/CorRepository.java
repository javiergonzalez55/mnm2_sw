package br.edu.ifsc.fln.gestaoveiculos.repository;

import br.edu.ifsc.fln.gestaoveiculos.model.domain.Cor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CorRepository extends JpaRepository<Cor, Integer> {
    Cor findById(int id);
}
