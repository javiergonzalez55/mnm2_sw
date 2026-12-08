package br.edu.ifsc.fln.gestaoveiculos.model.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@JsonPropertyOrder({
        "id",
        "nome",
        "celular",
        "email",
        "dataCadastro"
})

@Getter
@Setter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@NoArgsConstructor
@Entity
public class Cliente {

    @EqualsAndHashCode.Include
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "O nome do proprietário é obrigatório")
    @Size(max = 45, message = "O nome deve ter no máximo 45 caracteres")
    private String nome;

    @NotBlank(message = "O celular é obrigatório")
    @Size(max = 45, message = "Digite um número de celular válido!!")
    private String celular;

    @NotBlank(message = "O E-mail é obrigatório")
    @Size(max = 45, message = "O E-mail deve ter no máximo 45 caracteres")
    @Email(message = "Digite um E-mail válido!!")
    private String email;

    @NotNull(message = "A data de cadastro é obrigatória")
    @PastOrPresent(message = "Digite a data atual do cadatro")
    @JsonFormat(pattern = "dd-MM-yyyy")
    @Column(name = "dataCadastro")
    private LocalDate dataCadastro;

    @Override
    public String toString() {
        return nome;
    }
}
