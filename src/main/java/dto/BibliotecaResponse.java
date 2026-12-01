package dto;

import io.swagger.v3.oas.annotations.media.Schema;
import model.Biblioteca;

import java.time.LocalDateTime;

@Schema(description = "Jogo da biblioteca de um usuário")
public record BibliotecaResponse(

        @Schema(description = "Identificador do registro na biblioteca", example = "1")
        int id,

        @Schema(description = "Jogo adquirido")
        JogoResponse jogo,

        @Schema(description = "Data e hora em que o jogo entrou na biblioteca", example = "2026-12-01T14:30:00")
        LocalDateTime dataCompra
) {

    public static BibliotecaResponse from(Biblioteca biblioteca) {
        return new BibliotecaResponse(
                biblioteca.getId(),
                JogoResponse.from(biblioteca.getJogo()),
                biblioteca.getDataCompra());
    }
}
