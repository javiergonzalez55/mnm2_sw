package br.edu.ifsc.fln.gestaoveiculos.repository;

import br.edu.ifsc.fln.gestaoveiculos.model.domain.Veiculo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VeiculoRepository extends JpaRepository<Veiculo, Integer> {

    boolean existsByPlacaAndIdNot(String placa, Integer id);
    boolean existsByPlaca(String placa);
}
