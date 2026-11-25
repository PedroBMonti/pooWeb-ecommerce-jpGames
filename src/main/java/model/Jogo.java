package model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

@Entity
@Table(name = "jogo")
@Schema(description = "Entidade que representa um jogo digital na loja")
public class Jogo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Identificador único do jogo", example = "1")
    private int id;

    @NotBlank(message = "não pode ficar em branco")
    @Size(max = 150, message = "deve ter no máximo 150 caracteres")
    @Column(nullable = false, length = 150)
    @Schema(description = "Título do jogo", example = "Baldur's Gate 3")
    private String titulo;

    @NotBlank(message = "não pode ficar em branco")
    @Schema(description = "Descrição detalhada do jogo", example = "RPG tático baseado em D&D")
    private String descricao;

    @NotNull(message = "é obrigatório")
    @DecimalMin(value = "0.01", message = "deve ser maior que zero")
    @Digits(integer = 8, fraction = 2, message = "deve ter no máximo duas casas decimais")
    @Column(nullable = false, precision = 10, scale = 2)
    @Schema(description = "Preço do jogo em reais", example = "199.90")
    private BigDecimal preco;

    @Positive(message = "deve ser maior que zero")
    @Column(name = "categoria_id", nullable = false)
    @Schema(description = "ID da categoria do jogo", example = "1")
    private int categoriaId;

    @Size(max = 255, message = "deve ter no máximo 255 caracteres")
    @Column(name = "url_imagem")
    @Schema(description = "Caminho ou URL da imagem de capa", example = "img/baldurs.png")
    private String urlImagem;

    @Size(max = 100, message = "deve ter no máximo 100 caracteres")
    @Schema(description = "Estúdio desenvolvedor do jogo", example = "Larian Studios")
    private String desenvolvedora;

    @Column(name = "requisitos_minimos")
    @Schema(description = "Requisitos mínimos de sistema", example = "8 GB RAM, GTX 970")
    private String requisitosMinimos;

    @Column(name = "requisitos_recomendados")
    @Schema(description = "Requisitos recomendados de sistema", example = "16 GB RAM, RTX 2060")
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
        return preco != null ? preco.doubleValue() : 0.0;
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
