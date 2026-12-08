package br.edu.ifsc.fln.gestaoveiculos.repository;

import br.edu.ifsc.fln.gestaoveiculos.model.domain.Motor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MotorRepository extends JpaRepository<Motor, Integer> {

}
