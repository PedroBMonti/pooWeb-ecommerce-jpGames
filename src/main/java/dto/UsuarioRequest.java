package dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Dados para o cadastro público de um usuário (sempre criado com perfil cliente)")
public record UsuarioRequest(

        @NotBlank(message = "não pode ficar em branco")
        @Size(max = 100, message = "deve ter no máximo 100 caracteres")
        @Schema(description = "Nome completo do usuário", example = "João Pedro")
        String nome,

        @NotBlank(message = "não pode ficar em branco")
        @Email(message = "deve ser um e-mail válido")
        @Size(max = 100, message = "deve ter no máximo 100 caracteres")
        @Schema(description = "E-mail de acesso do usuário", example = "joao@email.com")
        String email,

        @NotBlank(message = "não pode ficar em branco")
        @Size(min = 6, max = 72, message = "deve ter entre 6 e 72 caracteres")
        @Schema(description = "Senha do usuário", example = "minha-senha")
        String senha,

        @Size(max = 50, message = "deve ter no máximo 50 caracteres")
        @Schema(description = "Apelido público do usuário", example = "JPMonti")
        String apelido,

        @Size(max = 255, message = "deve ter no máximo 255 caracteres")
        @Schema(description = "Caminho ou URL do avatar do usuário", example = "img/avatar1.png")
        String fotoUrl
) {
}