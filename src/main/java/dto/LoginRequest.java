package dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "Credenciais para fazer login")
public record LoginRequest(

        @NotBlank(message = "não pode ficar em branco")
        @Email(message = "deve ser um e-mail válido")
        @Schema(description = "E-mail do usuário", example = "admin@jpgames.com")
        String email,

        @NotBlank(message = "não pode ficar em branco")
        @Schema(description = "Senha do usuário", example = "minha-senha")
        String senha
) {
}