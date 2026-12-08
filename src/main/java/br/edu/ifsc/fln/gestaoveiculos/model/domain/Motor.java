package br.edu.ifsc.fln.gestaoveiculos.model.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
public class Motor {

    @Id
    @Column(name = "id_modelo")
    private int id;

    @Getter
    @Setter
    private int potencia;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_combustivel")
    @JsonProperty("combustivel")
    private ETipoCombustivel combustivel;

    @Setter
    @OneToOne
    @MapsId
    @JoinColumn(name = "id_modelo")
    private Modelo modelo;

}
