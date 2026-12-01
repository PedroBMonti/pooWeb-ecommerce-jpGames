package dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Dados para cadastrar ou atualizar uma categoria")
public record CategoriaRequest(

        @NotBlank(message = "não pode ficar em branco")
        @Size(max = 50, message = "deve ter no máximo 50 caracteres")
        @Schema(description = "Nome da categoria", example = "RPG")
        String nome
) {
}
