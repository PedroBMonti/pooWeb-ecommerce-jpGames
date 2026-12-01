package dto;

import io.swagger.v3.oas.annotations.media.Schema;
import model.Categoria;

@Schema(description = "Categoria retornada pela API")
public record CategoriaResponse(

        @Schema(description = "Identificador único da categoria", example = "1")
        int id,

        @Schema(description = "Nome da categoria", example = "RPG")
        String nome
) {

    public static CategoriaResponse from(Categoria categoria) {
        return new CategoriaResponse(categoria.getId(), categoria.getNome());
    }
}
