package br.edu.ifsc.fln.gestaoveiculos.model.domain;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@JsonPropertyOrder({
        "id",
        "descricao",
        "marca",
        "categoria",

})

@Getter
@Setter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@NoArgsConstructor
@Entity
public class Modelo {

    @EqualsAndHashCode.Include
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "A descrição é obrigatória")
    private String descricao;

    @NotNull(message = "Informe uma categoria válida: PEQUENO, MEDIO, GRANDE, MOTO, PADRAO")
    @Enumerated(EnumType.STRING)
    @Column(name = "categoria")
    private ECategoria categoria;

    @NotNull(message = "Informe uma marca válida")
    @ManyToOne
    @JoinColumn(name = "id_marca")
    private Marca marca;

    @OneToOne(
            mappedBy = "modelo",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.LAZY
    )
    @Getter
    @NotNull(message = "Informe uma motor válido para esse modelo")
    private Motor motor;

    public void setMotor(Motor motor) {
        this.motor = motor;

        if (motor != null) {
            motor.setModelo(this);
        }
    }

    @Override
    public String toString() {
        return descricao;
    }
}
