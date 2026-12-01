package dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

@Schema(description = "Dados para cadastrar ou atualizar um jogo")
public record JogoRequest(

        @NotBlank(message = "não pode ficar em branco")
        @Size(max = 150, message = "deve ter no máximo 150 caracteres")
        @Schema(description = "Título do jogo", example = "Baldur's Gate 3")
        String titulo,

        @NotBlank(message = "não pode ficar em branco")
        @Schema(description = "Descrição detalhada do jogo", example = "RPG tático baseado em D&D")
        String descricao,

        @NotNull(message = "é obrigatório")
        @Positive(message = "deve ser maior que zero")
        @Digits(integer = 8, fraction = 2, message = "deve ter no máximo duas casas decimais")
        @Schema(description = "Preço do jogo em reais", example = "199.90")
        BigDecimal preco,

        @NotNull(message = "é obrigatório")
        @Positive(message = "deve ser maior que zero")
        @Schema(description = "ID de uma categoria já cadastrada", example = "3")
        Integer categoriaId,

        @Size(max = 255, message = "deve ter no máximo 255 caracteres")
        @Schema(description = "Caminho ou URL da imagem de capa", example = "img/baldurs.png")
        String urlImagem,

        @Size(max = 100, message = "deve ter no máximo 100 caracteres")
        @Schema(description = "Estúdio desenvolvedor do jogo", example = "Larian Studios")
        String desenvolvedora,

        @Schema(description = "Requisitos mínimos de sistema", example = "8 GB RAM, GTX 970")
        String requisitosMinimos,

        @Schema(description = "Requisitos recomendados de sistema", example = "16 GB RAM, RTX 2060")
        String requisitosRecomendados
) {
}