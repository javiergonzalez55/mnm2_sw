package br.edu.ifsc.fln.gestaoveiculos.api.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Getter;
import lombok.Setter;

@JsonPropertyOrder({
        "id",
        "placa",
        "observacoes",
        "proprietario",
        "modelo",
        "cor"
})

@Getter
@Setter
public class VeiculoResponseDTO {
    private Integer id;
    private String placa;
    private String observacoes;
    private ProprietarioResponseDTO proprietario;
    private ModeloResponseDTO modelo;
    private CorResponseDTO cor;
}
