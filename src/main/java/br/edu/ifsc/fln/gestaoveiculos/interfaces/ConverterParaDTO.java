package br.edu.ifsc.fln.gestaoveiculos.interfaces;

import br.edu.ifsc.fln.gestaoveiculos.api.dto.CorResponseDTO;
import br.edu.ifsc.fln.gestaoveiculos.api.dto.ModeloResponseDTO;
import br.edu.ifsc.fln.gestaoveiculos.api.dto.ProprietarioResponseDTO;
import br.edu.ifsc.fln.gestaoveiculos.api.dto.VeiculoResponseDTO;
import br.edu.ifsc.fln.gestaoveiculos.model.domain.Veiculo;

public interface ConverterParaDTO {
    public default VeiculoResponseDTO converterParaDTO(Veiculo veiculo) {
        VeiculoResponseDTO veiculoResponseDTO = new VeiculoResponseDTO();

        veiculoResponseDTO.setId(veiculo.getId());
        veiculoResponseDTO.setPlaca(veiculo.getPlaca());
        veiculoResponseDTO.setObservacoes(veiculo.getObservacoes());

        ProprietarioResponseDTO proprietario = new ProprietarioResponseDTO();
        proprietario.setNome(veiculo.getProprietario().getNome());
        proprietario.setEmail(veiculo.getProprietario().getEmail());

        ModeloResponseDTO modelo = new ModeloResponseDTO();
        modelo.setDescricao(veiculo.getModelo().getDescricao());

        CorResponseDTO cor = new CorResponseDTO();
        cor.setNome(veiculo.getCor().getNome());

        veiculoResponseDTO.setProprietario(proprietario);
        veiculoResponseDTO.setModelo(modelo);
        veiculoResponseDTO.setCor(cor);

        return veiculoResponseDTO ;
    }

}
