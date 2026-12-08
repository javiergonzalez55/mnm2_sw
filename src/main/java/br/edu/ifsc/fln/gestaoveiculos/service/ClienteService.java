package br.edu.ifsc.fln.gestaoveiculos.service;

import br.edu.ifsc.fln.gestaoveiculos.exceptions.RecursoNaoEncontradoException;
import br.edu.ifsc.fln.gestaoveiculos.exceptions.RegraNegocioException;
import br.edu.ifsc.fln.gestaoveiculos.model.domain.Cliente;
import br.edu.ifsc.fln.gestaoveiculos.repository.ClienteRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ClienteService {
    private final ClienteRepository repository;

    public List<Cliente> listar(){
        return repository.findAll();
    }

    public Cliente criar(Cliente cliente){

        if(repository.existsByEmail(cliente.getEmail())){
            throw new RegraNegocioException("E-mail já foi cadastrado");
        }
        return repository.save(cliente);
    }

    public Cliente buscarPorId(Integer id){
        return (repository.findById(id).orElseThrow(() ->
                new RecursoNaoEncontradoException("Cliente não encontrado: " + id)));
    }

    public Cliente buscarPorNome(String nome){

        return (repository.findByNomeContaining(nome).orElseThrow(() ->
                new RecursoNaoEncontradoException("Cliente não encontrado: " + nome)));
    }

    public Cliente atualizar(Integer id, Cliente cliente){
        cliente.setId(id);

        if (!repository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Cliente não encontrado: " + id);
        }

        if(repository.existsByEmail(cliente.getEmail())){
            throw new RegraNegocioException("E-mail já foi cadastrado");
        }

        return repository.save(cliente);
    }

    public void deletar(Integer id){

        if (!repository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Cliente não encontrado: " + id);
        }

        repository.deleteById(id);

    }

}


