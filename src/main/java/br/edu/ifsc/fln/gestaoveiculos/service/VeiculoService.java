package br.edu.ifsc.fln.gestaoveiculos.service;

import br.edu.ifsc.fln.gestaoveiculos.api.dto.*;
import br.edu.ifsc.fln.gestaoveiculos.interfaces.ConverterParaDTO;
import br.edu.ifsc.fln.gestaoveiculos.exceptions.RecursoNaoEncontradoException;
import br.edu.ifsc.fln.gestaoveiculos.exceptions.RegraNegocioException;
import br.edu.ifsc.fln.gestaoveiculos.model.domain.Veiculo;
import br.edu.ifsc.fln.gestaoveiculos.repository.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class VeiculoService implements ConverterParaDTO{
    private final VeiculoRepository veiculoRepository;
    private final ModeloRepository modeloRepository;
    private final ClienteRepository clienteRepository;
    private final CorRepository corRepository;
    private final ModelMapper modelMapper;

    public List<VeiculoResponseDTO> listar(){

       return veiculoRepository.findAll()
                .stream()
                .map(this::converterParaDTO)
                .toList();
    }

    public VeiculoResponseDTO buscar(Integer id) {
        Veiculo veiculo = veiculoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Veículo não encontrado"));

        return ConverterParaDTO.super.converterParaDTO(veiculo);
    }

    public VeiculoResponseDTO criar(VeiculoRequestDTO veiculo){

        if (veiculoRepository.existsByPlaca(veiculo.getPlaca())) {
            throw new RegraNegocioException("Placa já foi cadastrada");
        }

        Veiculo veiculoCriado = modelMapper.map(veiculo, Veiculo.class);

        veiculoCriado.setProprietario(
                clienteRepository.findById(veiculo.getProprietario().getId())
                        .orElseThrow(() -> new RegraNegocioException("Proprietário não encontrado"))
        );

        veiculoCriado.setModelo(
                modeloRepository.findById(veiculo.getModelo().getId())
                        .orElseThrow(() -> new RegraNegocioException("Modelo não encontrado"))
        );

        veiculoCriado.setCor(
                corRepository.findById(veiculo.getCor().getId())

        );

        Veiculo salvo = veiculoRepository.save(veiculoCriado);

        return modelMapper.map(salvo, VeiculoResponseDTO.class);

    }

    public VeiculoResponseDTO atualizar(Integer id, VeiculoRequestDTO veiculo){

        if (veiculoRepository.existsByPlacaAndIdNot(veiculo.getPlaca(), id)) {
            throw new RegraNegocioException("Placa já foi cadastrada");
        }

        Veiculo veiculoAtualizado = modelMapper.map(veiculo, Veiculo.class);

        veiculoAtualizado.setProprietario(
                clienteRepository.findById(veiculo.getProprietario().getId())
                        .orElseThrow(() -> new RegraNegocioException("Proprietário não encontrado"))
        );

        veiculoAtualizado.setModelo(
                modeloRepository.findById(veiculo.getModelo().getId())
                        .orElseThrow(() -> new RegraNegocioException("Modelo não encontrado"))
        );

        veiculoAtualizado.setCor(
                corRepository.findById(veiculo.getCor().getId())

        );

        veiculoAtualizado.setId(id);

        Veiculo salvo = veiculoRepository.save(veiculoAtualizado);

        return modelMapper.map(salvo, VeiculoResponseDTO.class);

    }

    public void deletar(@PathVariable Integer id){

        if (!veiculoRepository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Veículo não encontrado: " + id);
        }

        veiculoRepository.deleteById(id);
    }
}
