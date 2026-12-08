package br.edu.ifsc.fln.gestaoveiculos.model.domain;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@JsonPropertyOrder({
        "id",
        "placa",
        "observacoes",
        "proprietario",
        "cor",
        "modelo"

})

@Getter
@Setter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@NoArgsConstructor
@Entity
public class Veiculo {

    @EqualsAndHashCode.Include
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "A placa é obrigatória")
    @Size(max = 8, message = "Digite uma placa válida!!")
    private String placa;

    @Size(max = 45, message = "O tamanho máximo para observações é de 45 caracteres")
    private String observacoes;

    @NotNull(message = "Informe o proprietário desse veículo")
    @ManyToOne
    @JoinColumn(name = "id_cliente")
    private Cliente proprietario;

    @NotNull(message = "Informe a cor desse veículo")
    @ManyToOne
    @JoinColumn(name = "id_cor")
    private Cor cor;

    @NotNull(message = "Informe o modelo desse veículo")
    @ManyToOne
    @JoinColumn(name = "id_modelo")
    private Modelo modelo;

    @Override
    public String toString() {
        return placa;
    }
}
