package br.com.almeida.exerciciossb.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

@NoArgsConstructor
@Getter
@Setter
@ToString
@Entity
@Table(name = "PRODUTO")
public class Produto {

    public Produto(String nome) {
        this.nome = nome.toUpperCase();
    }

    public Produto(String nome, BigDecimal preco, BigDecimal desconto) {
        this.nome = nome.toUpperCase();
        this.preco = preco;
        this.desconto = desconto;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull
    @NotBlank
    @Size(max = 100)
    @Column(name = "NOME", length = 100, nullable = false)
    private String nome = "";

    @NotNull
    @Min(0)
    @Column(name = "PRECO", precision = 19, scale = 2, nullable = false)
    private BigDecimal preco = BigDecimal.ZERO;

    @NotNull
    @Min(0)
    @Column(name = "DESCONTO", precision = 19, scale = 2, nullable = false)
    private BigDecimal desconto = BigDecimal.ZERO;

}
