package br.edu.ifsc.fln.gestaoveiculos.service;

import br.edu.ifsc.fln.gestaoveiculos.exceptions.RecursoNaoEncontradoException;
import br.edu.ifsc.fln.gestaoveiculos.model.domain.Marca;
import br.edu.ifsc.fln.gestaoveiculos.repository.MarcaRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class MarcaService {
    private final MarcaRepository repository;

    public List<Marca> listar(){
        return repository.findAll();
    }

    public Marca buscar(Integer id){
        return repository.findById(id).orElseThrow(() ->
                new RecursoNaoEncontradoException("Marca não encontrada: " + id));
    }

    public Marca criar(Marca marca){
        return repository.save(marca);
    }

    public Marca atualizar(Integer id, Marca marca){

        if (!repository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Marca não encontrada: " + id);
        }

        marca.setId(id);

        return repository.save(marca);
    }

    public void deletar(Integer id){

        if (!repository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Marca não encontrada: " + id);
        }

        repository.deleteById(id);
    }
}
