package br.edu.ifsc.fln.gestaoveiculos.api.dto;

import br.edu.ifsc.fln.gestaoveiculos.model.domain.Cliente;
import br.edu.ifsc.fln.gestaoveiculos.model.domain.Cor;
import br.edu.ifsc.fln.gestaoveiculos.model.domain.Modelo;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VeiculoRequestDTO{
        @NotBlank(message = "A placa é obrigatória")
        @Size(max = 8, message = "Digite uma placa válida!!")
        private String placa;
        @Size(max = 45, message = "O tamanho máximo para observações é de 45 caracteres")
        private String observacoes;
        @NotNull(message = "Informe o proprietário desse veículo")
        private Cliente proprietario;
        @NotNull(message = "Informe o modelo desse veículo")
        private Modelo modelo;
        @NotNull(message = "Informe a cor desse veículo")
        private Cor cor;
        
}



