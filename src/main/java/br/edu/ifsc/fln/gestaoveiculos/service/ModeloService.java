package br.edu.ifsc.fln.gestaoveiculos.service;

import br.edu.ifsc.fln.gestaoveiculos.exceptions.RecursoNaoEncontradoException;
import br.edu.ifsc.fln.gestaoveiculos.model.domain.Modelo;
import br.edu.ifsc.fln.gestaoveiculos.repository.MarcaRepository;
import br.edu.ifsc.fln.gestaoveiculos.repository.ModeloRepository;
import br.edu.ifsc.fln.gestaoveiculos.repository.MotorRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ModeloService {
    private final ModeloRepository modeloRepository;
    private final MarcaRepository marcaRepository;
    private final MotorRepository motorRepository;

    public List<Modelo> listar(){
        return modeloRepository.findAll();
    }

    public Modelo buscar(Integer id){
        return modeloRepository.findById(id).orElseThrow(() ->
                new RecursoNaoEncontradoException("Modelo não encontrado: " + id));
    }

    public Modelo criar(Modelo modelo){

        modelo.setMarca(marcaRepository.findById(modelo.getMarca().getId()).get());

        modelo = modeloRepository.save(modelo);

        return modelo;

    }

    public Modelo atualizar(Integer id, Modelo modelo){

        if (!modeloRepository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Modelo não encontrado: " + id);
        }

        modelo.setDescricao(modelo.getDescricao());

        modelo.setMarca(
                marcaRepository.findById(modelo.getMarca().getId())
                        .orElseThrow(() -> new RecursoNaoEncontradoException("Marca não encontrada"))
        );

        modelo.setMotor(
                motorRepository.findById(id)
                        .orElseThrow(() -> new RecursoNaoEncontradoException("Motor não encontrado"))
        );

        return modeloRepository.save(modelo);

    }

    public void deletar(Integer id){

        if (!modeloRepository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Modelo não encontrado: " + id);
        }

        modeloRepository.deleteById(id);
    }
}
