package model;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "jogo")
public class Jogo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String titulo;

    private String descricao;

    @Column(precision = 10, scale = 2)
    private BigDecimal preco;

    @Column(name = "categoria_id")
    private int categoriaId;

    @Column(name = "url_imagem")
    private String urlImagem;

    private String desenvolvedora;

    @Column(name = "requisitos_minimos")
    private String requisitosMinimos;

    @Column(name = "requisitos_recomendados")
    private String requisitosRecomendados;

    public Jogo() {
    }

    public Jogo(int id, String titulo, String descricao, double preco, int categoriaId, String urlImagem) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.preco = BigDecimal.valueOf(preco);
        this.categoriaId = categoriaId;
        this.urlImagem = urlImagem;
    }

    public Jogo(int id, String titulo, String descricao, double preco, int categoriaId, String urlImagem,
                String desenvolvedora, String requisitosMinimos, String requisitosRecomendados) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.preco = BigDecimal.valueOf(preco);
        this.categoriaId = categoriaId;
        this.urlImagem = urlImagem;
        this.desenvolvedora = desenvolvedora;
        this.requisitosMinimos = requisitosMinimos;
        this.requisitosRecomendados = requisitosRecomendados;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public double getPreco() {
        return preco.doubleValue();
    }

    public void setPreco(double preco) {
        this.preco = BigDecimal.valueOf(preco);
    }

    public int getCategoriaId() {
        return categoriaId;
    }

    public void setCategoriaId(int categoriaId) {
        this.categoriaId = categoriaId;
    }

    public String getUrlImagem() {
        return urlImagem;
    }

    public void setUrlImagem(String urlImagem) {
        this.urlImagem = urlImagem;
    }

    public String getDesenvolvedora() {
        return desenvolvedora;
    }

    public void setDesenvolvedora(String desenvolvedora) {
        this.desenvolvedora = desenvolvedora;
    }

    public String getRequisitosMinimos() {
        return requisitosMinimos;
    }

    public void setRequisitosMinimos(String requisitosMinimos) {
        this.requisitosMinimos = requisitosMinimos;
    }

    public String getRequisitosRecomendados() {
        return requisitosRecomendados;
    }

    public void setRequisitosRecomendados(String requisitosRecomendados) {
        this.requisitosRecomendados = requisitosRecomendados;
    }
}