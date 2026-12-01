package dto;

import io.swagger.v3.oas.annotations.media.Schema;
import model.Jogo;

import java.math.BigDecimal;

@Schema(description = "Jogo retornado pela API")
public record JogoResponse(

        @Schema(description = "Identificador único do jogo", example = "1")
        int id,

        @Schema(description = "Título do jogo", example = "Baldur's Gate 3")
        String titulo,

        @Schema(description = "Descrição detalhada do jogo", example = "RPG tático baseado em D&D")
        String descricao,

        @Schema(description = "Preço do jogo em reais", example = "199.90")
        BigDecimal preco,

        @Schema(description = "ID da categoria do jogo", example = "3")
        int categoriaId,

        @Schema(description = "Nome da categoria do jogo", example = "RPG")
        String categoriaNome,

        @Schema(description = "Caminho ou URL da imagem de capa", example = "img/baldurs.png")
        String urlImagem,

        @Schema(description = "Estúdio desenvolvedor do jogo", example = "Larian Studios")
        String desenvolvedora,

        @Schema(description = "Requisitos mínimos de sistema", example = "8 GB RAM, GTX 970")
        String requisitosMinimos,

        @Schema(description = "Requisitos recomendados de sistema", example = "16 GB RAM, RTX 2060")
        String requisitosRecomendados
) {

    public static JogoResponse from(Jogo jogo) {
        return new JogoResponse(
                jogo.getId(),
                jogo.getTitulo(),
                jogo.getDescricao(),
                jogo.getPreco(),
                jogo.getCategoria().getId(),
                jogo.getCategoria().getNome(),
                jogo.getUrlImagem(),
                jogo.getDesenvolvedora(),
                jogo.getRequisitosMinimos(),
                jogo.getRequisitosRecomendados());
    }
}