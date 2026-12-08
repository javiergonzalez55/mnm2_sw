package br.edu.ifsc.fln.gestaoveiculos.service;

import br.edu.ifsc.fln.gestaoveiculos.model.domain.Cor;
import br.edu.ifsc.fln.gestaoveiculos.repository.CorRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Transactional
public class CorService {
    private final CorRepository repository;

    public Cor buscar(int id){
        return repository.findById(id);
    }
}
