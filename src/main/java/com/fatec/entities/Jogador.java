package com.fatec.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "jogadores")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Jogador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private String selecao;

    @Column(nullable = false)
    private String posicao;

    @Column(nullable = false)
    private Boolean obtida = false;

    public Jogador(String nome, String selecao, String posicao) {
        this.nome = nome;
        this.selecao = selecao;
        this.posicao = posicao;
        this.obtida = false;
    }
}
