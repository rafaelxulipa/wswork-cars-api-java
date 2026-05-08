package br.com.wswork.cars.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Table(name = "carro")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Carro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @Column(name = "timestamp_cadastro", nullable = false)
    private Long timestampCadastro;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "modelo_id", nullable = false)
    private Modelo modelo;

    @NotNull
    @Min(1900)
    @Column(nullable = false)
    private Integer ano;

    @NotBlank
    @Column(nullable = false)
    private String combustivel;

    @NotNull
    @Min(2) @Max(4)
    @Column(name = "num_portas", nullable = false)
    private Integer numPortas;

    @NotBlank
    @Column(nullable = false)
    private String cor;
}
