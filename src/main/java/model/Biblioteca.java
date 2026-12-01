package model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

/**
 * Entidade de associação entre Usuario e Jogo (relação muitos-para-muitos).
 * Fica como entidade própria, e não como @ManyToMany simples, porque a tabela
 * tem colunas além das chaves (id e data_compra).
 */
@Entity
@Table(name = "biblioteca")
public class Biblioteca {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "jogo_id", nullable = false)
    private Jogo jogo;

    @Column(name = "data_compra", nullable = false)
    private LocalDateTime dataCompra;

    public Biblioteca() {
    }

    public Biblioteca(Usuario usuario, Jogo jogo) {
        this.usuario = usuario;
        this.jogo = jogo;
        this.dataCompra = LocalDateTime.now();
    }

    public int getId() {
        return id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Jogo getJogo() {
        return jogo;
    }

    public LocalDateTime getDataCompra() {
        return dataCompra;
    }
}
